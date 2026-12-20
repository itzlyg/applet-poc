/*
 * Copyright (C) 2020-2026, Xie YuBin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package cn.sinozg.applet.biz.kafka.service.impl;

import cn.sinozg.applet.biz.kafka.MqUtil;
import cn.sinozg.applet.biz.kafka.service.KafkaProducerService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaParams;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaResult;
import cn.sinozg.applet.common.exception.AppException;
import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

/**
 *
 * @author xieyubin
 * @since 2026-12-13 21:12:22
 */
@Slf4j
@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {

    /**
     * Kafka模板类，提供发送消息的各种方法
     */
    @Resource
    private KafkaTemplate<String, KafkaMessageParams<?>> kafkaTemplate;

    /**
     * 事务Kafka模板类，用于发送事务消息
     */
    @Resource
    private KafkaTemplate<String, KafkaMessageParams<?>> transactionalKafkaTemplate;

    @Override
    public <T> KafkaResult send(T params, String topic) {
        return send(params, topic, null);
    }

    @Override
    public <T> KafkaResult send(T params, String topic, Long delay) {
        List<KafkaResult> list = send(Collections.singletonList(params), topic, delay);
        return list.getFirst();
    }

    @Override
    public <T> List<KafkaResult> send(List<T> list, String topic, Long delay) {
        List<KafkaMessageParams<T>> params = MqUtil.buildParams(list, KafkaParams.of(topic, delay));
        return send(params, false);
    }

    @Override
    public <T> KafkaResult send(KafkaMessageParams<T> params) {
        return sendMessage(params);
    }

    @Override
    public <T> List<KafkaResult> send(List<KafkaMessageParams<T>> list, boolean transactional) {
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        if (transactional) {
            return sendTransactional(list);
        } else {
            return sendMessage(list);
        }
    }

    @Override
    public boolean sendMessage(KafkaMessageParams<?> params, int retry) {
        for (int i = retry - 1; i >= 0; i--) {
            if (sendMessage(params).isSuccess()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 发送kafka消息
     * @param params 参数
     * @return 返回结果
     * @param <T> 数据
     */
    private <T> KafkaResult sendMessage(KafkaMessageParams<T> params) {
        List<KafkaResult> list = sendMessage(List.of(params));
        return list.getFirst();
    }

    /**
     * 批量发送消息
     * @param params 参数集合
     * @return 返回结果
     * @param <T> 类型
     */
    private <T> List<KafkaResult> sendMessage(List<KafkaMessageParams<T>> params) {
        List<CompletableFuture<KafkaResult>> futures = new ArrayList<>(params.size());
        CompletableFuture<SendResult<String, KafkaMessageParams<?>>> future;
        for (KafkaMessageParams<T> record : params) {
            if (StringUtils.isBlank(record.getBizId())) {
                future = kafkaTemplate.send(record.getTopic(), record);
            } else {
                future = kafkaTemplate.send(record.getTopic(), record.getBizId(), record);
            }
            // 如果此处不需要返回结果，直接可以不处理handle
            futures.add(future.handle((result, ex) -> sendResult(record.getId(), record.getTopic(), result, ex)));
        }
        // 等待本批次所有消息发送完成
        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();
        return futures.stream().map(CompletableFuture::join).toList();
    }

    /**
     * 使用事物的方式批量发送消息
     * @param params 消息集合
     * @return 返回集合
     * @param <T> 类型
     */
    private <T> List<KafkaResult> sendTransactional(List<KafkaMessageParams<T>> params){
        return transactionalKafkaTemplate.executeInTransaction(ko -> {
            List<KafkaResult> list = new ArrayList<>();
            for (KafkaMessageParams<T> p : params) {
                String topic = p.getTopic();
                KafkaResult kr;
                try {
                    SendResult<String, KafkaMessageParams<?>> result = ko.send(topic, p.getId(), p).get();
                    kr = sendResult(p.getId(), topic, result, null);
                } catch (InterruptedException | ExecutionException | AppException e) {
                    Throwable cause = e;
                    if (e instanceof InterruptedException) {
                        log.error("消息被中断！");
                        Thread.currentThread().interrupt();
                    } else {
                        cause = e.getCause() != null ? e.getCause() : e;
                    }
                    log.error("发送Kafka事务消息失败 ", cause);
                    throw new AppException("发送Kafka事务消息失败！");
                }
                list.add(kr);
            }
            return list;
        });
    }

    private KafkaResult sendResult(String id, String topic, SendResult<String, KafkaMessageParams<?>> result, Throwable ex) {
        if (ex == null) {
            RecordMetadata rm = result.getRecordMetadata();
            if (log.isDebugEnabled()) {
                log.debug("Kafka消息发送成功，主题：{}， 消息ID：{}，分区：{}，偏移量：{}", topic, id, rm.partition(), rm.offset());
            }
            return new KafkaResult(rm, id);
        } else {
            log.error("Kafka消息发送失败，主题：{}，消息ID：{}", topic, id, ex);
            return new KafkaResult(ex, id);
        }
    }
}
