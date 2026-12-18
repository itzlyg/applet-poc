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

import cn.sinozg.applet.biz.kafka.constant.KafkaConstant;
import cn.sinozg.applet.biz.kafka.enums.KafkaBizType;
import cn.sinozg.applet.biz.kafka.service.KafkaMessageTraceService;
import cn.sinozg.applet.biz.kafka.service.KafkaProducerService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaSendResult;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaTransactionalParams;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.SnowFlake;
import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author xieyubin
 * @since 2026-12-13 21:12:22
 */
@Slf4j
@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {

    /**
     * 消息轨迹服务
     */
    @Resource
    private KafkaMessageTraceService messageTraceService;

    /**
     * Kafka模板类，提供发送消息的各种方法
     */
    @Resource
    private KafkaTemplate<String, KafkaMessageEntity> kafkaTemplate;

    /**
     * 事务Kafka模板类，用于发送事务消息
     */
    @Resource
    private KafkaTemplate<String, KafkaMessageEntity> transactionalKafkaTemplate;

    /**
     * 发送普通、分区消息
     *
     * @param topic     主题名称
     * @param message   消息实体
     * @param partition 分区
     */
    @Override
    public void sendMessage(String topic, KafkaMessageEntity message, boolean partition) {
        checkParams(message, partition);
        if (partition) {
            topic = KafkaConstant.PARTITION_TOPIC;
        }
        // 记录消息发送前的轨迹
        messageTraceService.recordBeforeSend(message, topic);
        String messageId = message.getMessageId();
        log.info("发送Kafka分区消息，主题：{}，消息ID：{}，业务ID：{}，业务类型：{}", topic, messageId, message.getBizId(), message.getBizType());
        // 发送消息，使用业务ID作为key，如果分区，配合自定义分区策略
        KafkaSendResult sr = KafkaSendResult.of(topic, messageId, partition);
        CompletableFuture<SendResult<String, KafkaMessageEntity>> future = kafkaTemplate.send(topic, message.getBizId(), message);
        // 处理发送结果
        future.whenComplete((result, ex) -> sendResult(result, sr, ex));
    }

    /**
     * 发送事务消息<br/>
     * 主要场景是多个消息发送的时候，有事物。保证事物的前提是必须使用同一个 OperationsCallback<br/>
     * 测试数据库和kafka 合在一起的事物，默认为数据库的事物，kafka的事物通过executeInTransaction 实现，进而同时保证2个事物都成功
     * @param list 消息集合
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void sendTransactionalMessage(List<KafkaTransactionalParams> list) {
        String topic;
        for (KafkaTransactionalParams p : list) {
            checkParams(p.getMessage(), false);
            topic = StringUtils.defaultIfBlank(p.getTopic(), KafkaConstant.TRANSACTIONAL_TOPIC);
            // 记录消息发送前的轨迹
            messageTraceService.recordBeforeSend(p.getMessage(), topic);
            p.setTopic(topic);
        }
        transactionalKafkaTemplate.executeInTransaction(ko -> {
            for (KafkaTransactionalParams p : list) {
                KafkaMessageEntity me = p.getMessage();
                String messageId = me.getMessageId();
                String et = p.getTopic();
                KafkaSendResult sr = KafkaSendResult.of(et, messageId, "事物");
                log.info("发送Kafka事务消息，主题：{}，消息ID：{}，业务类型：{}", et, messageId, me.getBizType());
                try {
                    if (Strings.CI.equals(KafkaBizType.USER_REGISTER.getCode(), me.getBizType()) && me.getExtra().endsWith("2")) {
                        throw new AppException("测试事物异常，---");
                    }
                    SendResult<String, KafkaMessageEntity> result = ko.send(et, messageId, me).get();
                    sendResult(result, sr, null);
                } catch (InterruptedException | ExecutionException | AppException e) {
                    Throwable cause = e;
                    if (e instanceof InterruptedException) {
                        log.error("消息被中断！");
                        Thread.currentThread().interrupt();
                    } else {
                        cause = e.getCause() != null ? e.getCause() : e;
                    }
                    sendResult(null, sr, cause);
                    throw new AppException("发送Kafka事务消息失败！");
                }
            }
            return null;
        });
    }

    /**
     * 片段消息是否发生成功
     *
     * @param result 结果
     * @param r      参数
     * @param ex     异常
     */
    private void sendResult(SendResult<String, KafkaMessageEntity> result, KafkaSendResult r, Throwable ex) {
        if (ex == null) {
            RecordMetadata rm = result.getRecordMetadata();
            log.info("Kafka消息发送成功，主题：{}，消息类型：{}， 消息ID：{}，分区：{}，偏移量：{}", r.topic(), r.type(), r.messageId(), rm.partition(), rm.offset());
            // 记录消息发送成功的轨迹
            messageTraceService.recordSend(r.messageId(), rm.partition(), rm.offset(), null);
        } else {
            log.error("Kafka消息发送失败，主题：{}，消息类型：{}，消息ID：{}", r.topic(), r.type(), r.messageId(), ex);
            // 记录消息发送失败的轨迹
            messageTraceService.recordSend(r.messageId(), null, null, ex.getMessage());
        }
    }

    /**
     * 校验参数
     *
     * @param params 参数
     * @param biz    是否校验业务ID
     */
    private void checkParams(KafkaMessageEntity params, boolean biz) {
        if (params == null) {
            throw new AppException("消息实体不能为空");
        }
        if (biz && StringUtils.isBlank(params.getBizId())) {
            throw new AppException("业务ID不能为空");
        }
        // 确保消息ID和创建时间不为空
        if (StringUtils.isBlank(params.getMessageId())) {
            params.setMessageId(SnowFlake.genId());
        }
        if (params.getCreateTime() == null) {
            params.setCreateTime(LocalDateTime.now());
        }
    }
}
