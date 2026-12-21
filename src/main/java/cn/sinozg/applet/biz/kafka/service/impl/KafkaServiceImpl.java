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
import cn.sinozg.applet.biz.kafka.constant.KafkaConstant;
import cn.sinozg.applet.biz.kafka.service.KafkaMessageTraceService;
import cn.sinozg.applet.biz.kafka.service.KafkaProducerService;
import cn.sinozg.applet.biz.kafka.service.KafkaService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaParams;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaResult;
import cn.sinozg.applet.biz.kafka.vo.request.KafkaSendRequest;
import cn.sinozg.applet.biz.kafka.vo.response.KafkaTopicDetailResponse;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.JsonUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.DescribeTopicsResult;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.apache.kafka.clients.admin.TopicDescription;
import org.apache.kafka.common.Node;
import org.apache.kafka.common.TopicPartitionInfo;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author xieyubin
 * @since 2026-12-16 21:03:27
 */
@Slf4j
@Service
public class KafkaServiceImpl implements KafkaService {

    @Resource
    private KafkaAdmin kafkaAdmin;

    @Resource
    private KafkaProducerService kafkaProducerService;

    @Resource
    private KafkaMessageTraceService messageTraceService;

    @Override
    public List<String> topicList() {
        try (AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            ListTopicsResult topicsResult = adminClient.listTopics();
            Set<String> topicNames = topicsResult.names().get();
            return new ArrayList<>(topicNames);
        } catch (Exception e) {
            log.error("topic List error", e);
            throw new AppException("获取主题失败！");
        }
    }

    @Override
    public List<KafkaTopicDetailResponse> topicDetail(String topic) {
        List<KafkaTopicDetailResponse> list = new ArrayList<>();
        try (AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            DescribeTopicsResult describeResult = adminClient.describeTopics(Collections.singleton(topic));
            TopicDescription topicDescription = describeResult.topicNameValues().get(topic).get();
            for (TopicPartitionInfo tp : topicDescription.partitions()) {
                List<Integer> replicas = tp.replicas().stream()
                        .map(Node::id).collect(Collectors.toList());
                list.add(new KafkaTopicDetailResponse(tp.partition(), replicas));
            }
        } catch (Exception e) {
            log.error("topic Detail error", e);
            throw new AppException("获取主题详情失败！");
        }
        return list;
    }

    @Override
    public void sendDelayMessage(KafkaSendRequest request) {
        KafkaMessageEntity entity = createEntity(request);
        // 延迟一分钟
        log.info("发送延迟消息。。。");
        Long delay = System.currentTimeMillis() + 60000L;
        KafkaMessageParams<KafkaMessageEntity> kmp = MqUtil.buildParams(entity, KafkaParams.of(KafkaConstant.NORMAL_TOPIC, delay));
        List<KafkaResult> results = kafkaProducerService.send(List.of(kmp), KafkaConstant.TOPIC_DELAY_MSG);
        log.info("发送延迟消息 返回的结果为:{}", JsonUtil.toJson(results.getFirst()));
    }

    @Override
    public String sendMessage(KafkaSendRequest params, String bizId, boolean partition) {
        String topic = partition ? KafkaConstant.PARTITION_TOPIC : KafkaConstant.NORMAL_TOPIC;
        KafkaMessageEntity entity = createEntity(params);
        KafkaMessageParams<KafkaMessageEntity> kmp = MqUtil.buildParams(entity, KafkaParams.ofBiz(topic, bizId));
        // 记录消息发送前的轨迹
        messageTraceService.recordBeforeSend(List.of(kmp));
        String messageId = kmp.getId();
        log.info("发送Kafka分区消息，主题：{}，消息ID：{}，业务ID：{}，业务类型：{}", topic, messageId, bizId, kmp.getBizType());
        KafkaResult result = kafkaProducerService.send(kmp);
        log.info("分区 {} 消息发送成功，消息ID：{}", partition, kmp.getId());
        messageTraceService.recordSend(List.of(result));
        return kmp.getId();
    }

    /**
     * 发送事务消息<br/>
     * 主要场景是多个消息发送的时候，有事物。保证事物的前提是必须使用同一个 OperationsCallback<br/>
     * 测试数据库和kafka 合在一起的事物，默认为数据库的事物，kafka的事物通过executeInTransaction 实现，进而同时保证2个事物都成功
     * @param params 消息集合
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String sendTransactionalMessage(KafkaSendRequest params){
        List<KafkaMessageEntity> list = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            KafkaMessageEntity entity = createEntity(params);
            entity.setExtra(entity.getExtra() + "<>" + i);
            list.add(entity);
        }
        String topic = KafkaConstant.TRANSACTIONAL_TOPIC;
        List<KafkaMessageParams<KafkaMessageEntity>> kmp = MqUtil.buildParams(list, KafkaParams.of(topic, params.getBizId(), params.getBizType(), null));
        // 记录消息发送前的轨迹
        messageTraceService.recordBeforeSend(PojoUtil.cast(kmp));
        List<KafkaResult> result = kafkaProducerService.send(kmp, null, true);
        messageTraceService.recordSend(result);
        return null;
    }

    private KafkaMessageEntity createEntity(KafkaSendRequest params) {
        KafkaMessageEntity message = new KafkaMessageEntity();
        message.setContent(params.getContent());
        message.setExtra(params.getExtra());
        return message;
    }
}
