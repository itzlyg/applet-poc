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
import cn.sinozg.applet.biz.kafka.service.KafkaProducerService;
import cn.sinozg.applet.biz.kafka.service.KafkaService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaTransactionalParams;
import cn.sinozg.applet.biz.kafka.vo.request.KafkaSendRequest;
import cn.sinozg.applet.biz.kafka.vo.response.KafkaTopicDetailResponse;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.SnowFlake;
import jakarta.annotation.Resource;
import java.time.LocalDateTime;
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
    public String sendMessage(KafkaSendRequest params, boolean partition) {
        String topicName = partition ? KafkaConstant.PARTITION_TOPIC : KafkaConstant.NORMAL_TOPIC;
        KafkaMessageEntity entity = createEntity(params);
        kafkaProducerService.sendMessage(topicName, entity, partition);
        log.info("分区 {} 消息发送成功，消息ID：{}", partition , entity.getMessageId());
        return entity.getMessageId();
    }

    @Override
    public String sendTransactionalMessage(KafkaSendRequest params){
        List<KafkaTransactionalParams> list = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            KafkaMessageEntity entity = createEntity(params);
            entity.setExtra(entity.getExtra() + "<>" + i);
            list.add(new KafkaTransactionalParams(null, entity));
        }
        kafkaProducerService.sendTransactionalMessage(list);
        return null;
    }

    private KafkaMessageEntity createEntity(KafkaSendRequest params) {
        KafkaMessageEntity message = new KafkaMessageEntity();
        message.setMessageId(SnowFlake.genId());
        message.setContent(params.getContent());
        message.setBizId(params.getBizId());
        message.setBizType(params.getBizType());
        message.setCreateTime(LocalDateTime.now());
        message.setExtra(params.getExtra());
        return message;
    }
}
