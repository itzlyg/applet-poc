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
import cn.sinozg.applet.biz.kafka.enums.KafkaBizType;
import cn.sinozg.applet.biz.kafka.factory.RocksStore;
import cn.sinozg.applet.biz.kafka.service.KafkaMessageTraceService;
import cn.sinozg.applet.biz.kafka.service.KafkaProducerService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.common.constant.Constants;
import cn.sinozg.applet.common.utils.JsonUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import cn.sinozg.applet.common.utils.SnowFlake;
import jakarta.annotation.Resource;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author xieyubin
 * @since 2026-12-13 21:16:38
 */
@Slf4j
@Service
public class KafkaConsumerServiceImpl {
    /**
     * 消息轨迹服务
     */
    @Resource
    private KafkaMessageTraceService messageTraceService;

    @Resource
    private KafkaProducerService kafkaProducerService;

    /**
     * 消费普通消息
     *
     * @param message 消息记录
     * @param ack 确认对象
     * @param topic 主题名称
     * @param partition 分区号
     * @param offset 偏移量
     */
    @KafkaListener(topics = KafkaConstant.NORMAL_TOPIC, groupId = KafkaConstant.NORMAL_CONSUMER_GROUP)
    public void consumeNormalMessage(KafkaMessageParams<?> message, Acknowledgment ack,
                                     @Header(KafkaHeaders.RECEIVED_TOPIC) String topic, @Header(KafkaHeaders.RECEIVED_PARTITION) int partition, @Header(KafkaHeaders.OFFSET) long offset) {
        Objects.requireNonNull(message, "消息内容不能为空");
        log.info("接收到普通消息，主题：{}，分区：{}，偏移量：{}，消息ID：{}，业务类型：{}", topic, partition, offset, message.getId(), message.getBizType());
        try {
            // 处理消息的业务逻辑
            processMessage(message);
            // 记录消费成功轨迹
            messageTraceService.recordConsume(message.getId(), partition, offset, null);
            // 手动确认消息
            ack.acknowledge();
            log.info("普通消息处理成功并确认，主题：{}，消息ID：{}", topic, message.getId());
        } catch (Exception e) {
            // 记录消费失败轨迹
            messageTraceService.recordConsume(message.getId(), partition, offset, e.getMessage());
            log.error("普通消息处理失败，主题：{}，消息ID：{}", topic, message.getId(), e);
            // 手动确认消息（将失败消息标记为已消费，避免无限重试）
            // 如果需要将消息发送到死信队列，可以不确认并配置死信转发
            ack.acknowledge();
        }
    }

    /**
     * 消费分区消息
     *
     * @param message 消息记录
     * @param ack 确认对象
     * @param topic 主题名称
     * @param partition 分区号
     * @param offset 偏移量
     */
    @KafkaListener(topics = KafkaConstant.PARTITION_TOPIC, groupId = KafkaConstant.PARTITION_CONSUMER_GROUP)
    public void consumePartitionMessage(KafkaMessageParams<?> message, Acknowledgment ack,
                                        @Header(KafkaHeaders.RECEIVED_TOPIC) String topic, @Header(KafkaHeaders.RECEIVED_PARTITION) int partition, @Header(KafkaHeaders.OFFSET) long offset) {
        Objects.requireNonNull(message, "消息内容不能为空");
        log.info("接收到分区消息，主题：{}，分区：{}，偏移量：{}，消息ID：{}，业务ID：{}，业务类型：{}",
                topic, partition, offset, message.getId(), message.getBizId(), message.getBizType());
        try {
            // 处理消息的业务逻辑
            processMessage(message);
            // 记录消费成功轨迹
            messageTraceService.recordConsume(message.getId(), partition, offset, null);
            // 手动确认消息
            ack.acknowledge();
            log.info("分区消息处理成功并确认，主题：{}，消息ID：{}", topic, message.getId());
        } catch (Exception e) {
            // 记录消费失败轨迹
            messageTraceService.recordConsume(message.getId(), partition, offset, e.getMessage());
            log.error("分区消息处理失败，主题：{}，消息ID：{}", topic, message.getId(), e);
            ack.acknowledge();
        }
    }

    /**
     * 消费事务消息
     *
     * @param records 消息记录
     * @param ack 确认对象
     * @param topics 主题名称
     * @param partitions 分区号
     * @param offsets 偏移量
     */
    @Transactional(rollbackFor = Exception.class)
    @KafkaListener(topics = KafkaConstant.TRANSACTIONAL_TOPIC, groupId = KafkaConstant.TRANSACTIONAL_CONSUMER_GROUP)
    public void consumeTransactionalMessage(List<KafkaMessageParams<?>> records, Acknowledgment ack,
                                             @Header(KafkaHeaders.RECEIVED_TOPIC) List<String> topics, @Header(KafkaHeaders.RECEIVED_PARTITION) List<Integer> partitions, @Header(KafkaHeaders.OFFSET) List<Long> offsets) {
        log.info("事物 接收到批量消息，数量：{}", records.size());
        for (int i = 0, j = records.size(); i < j; i++) {
            KafkaMessageParams<?> message = records.get(i);
            if (message == null) {
                continue;
            }
            String topic = topics.get(i);
            int partition = partitions.get(i);
            long offset = offsets.get(i);
            log.error("接收到死信消息，主题：{}，分区：{}，偏移量：{}，消息ID：{}，业务类型：{}", topic, partition, offset, message.getId(), message.getBizType());
            try {
                // 处理消息的业务逻辑
                processMessage(message);
                // 这里可以添加数据库操作等其他事务操作
                // 记录消费成功轨迹
                messageTraceService.recordConsume(message.getId(), partition, offset, null);
            } catch (Exception e) {
                // 记录消费失败轨迹
                messageTraceService.recordConsume(message.getId(), partition, offset, e.getMessage());
                log.error("事务消息处理失败，主题：{}，消息ID：{}", topic, message.getId(), e);
                // 事务会回滚，消息不会被确认，将被重新消费
            }
        }
        ack.acknowledge();
    }

    /**
     * 消费死信消息
     *
     * @param message 消息记录
     * @param ack 确认对象
     * @param topic 主题名称
     * @param partition 分区号
     * @param offset 偏移量
     */
    @KafkaListener(topics = KafkaConstant.DEAD_LETTER_TOPIC, groupId = KafkaConstant.DEAD_LETTER_CONSUMER_GROUP)
    public void consumeDeadLetterMessage(KafkaMessageParams<?> message, Acknowledgment ack,
                                         @Header(KafkaHeaders.RECEIVED_TOPIC) String topic, @Header(KafkaHeaders.RECEIVED_PARTITION) int partition, @Header(KafkaHeaders.OFFSET) long offset) {
        Objects.requireNonNull(message, "消息内容不能为空");
        log.error("接收到死信消息，主题：{}，分区：{}，偏移量：{}，消息ID：{}，业务类型：{}", topic, partition, offset, message.getId(), message.getBizType());
        try {
            // 处理死信消息的业务逻辑，通常需要人工干预
            processDeadLetterMessage(message);
            // 记录消费成功轨迹
            messageTraceService.recordConsume(message.getId(), partition, offset, null);
            // 手动确认消息
            ack.acknowledge();
            log.info("死信消息处理成功并确认，主题：{}，消息ID：{}", topic, message.getId());
        } catch (Exception e) {
            // 记录消费失败轨迹
            messageTraceService.recordConsume(message.getId(), partition, offset, e.getMessage());
            log.error("死信消息处理失败，主题：{}，消息ID：{}", topic, message.getId(), e);
            ack.acknowledge();
        }
    }

    @KafkaListener(topics = KafkaConstant.TOPIC_DELAY_MSG, groupId = KafkaConstant.TRANSACTIONAL_CONSUMER_GROUP)
    public void delayMessage(List<KafkaMessageParams<?>> records, Acknowledgment ack) {
        log.info("延迟队列 接收到批量消息，数量：{}", records.size());
        Map<String, String> map = new IdentityHashMap<>();
        for (KafkaMessageParams<?> record : records) {
            KafkaMessageParams<?> params = toDelayParams(record);
            if (params == null) {
                continue;
            }
            map.put(params.getId(), JsonUtil.toJson(params));
        }
        if (MapUtils.isNotEmpty(map)) {
            // 批量插入
            log.info("批量接收Kafka延迟消息。。。。。数量为{}", map.size());
            RocksStore.batchPut(map);
        }
        ack.acknowledge();
    }


    /**
     * 转发消息到死信队列
     *
     * @param message 消息实体
     * @param topic 原主题
     * @param partition 原分区
     * @param offset 原偏移量
     * @param errorMsg 错误信息
     */
    private void forwardToDeadLetterQueue(KafkaMessageParams<?> message, String topic, int partition, long offset, String errorMsg) {
        Objects.requireNonNull(message, "消息实体不能为空");
        log.warn("将消息转发到死信队列，原主题：{}，，原分区：{}，原偏移量：{}, 消息ID：{}，错误信息：{}", topic, partition, offset, message.getId(), errorMsg);
        // 创建死信消息，添加原消息的元数据
        KafkaMessageParams<?> nm = new KafkaMessageParams<>();
        nm.setId(SnowFlake.genId());
        nm.setMessage(PojoUtil.cast(message.getMessage()));
        nm.setBizType(KafkaBizType.DEAD_LETTER.getCode());
        nm.setBizId(message.getBizId());
        nm.setTopic(KafkaConstant.DEAD_LETTER_TOPIC);
        // 发送到死信主题
        kafkaProducerService.send(nm);
    }

    /**
     * 处理消息的业务逻辑<br/>
     * 还可以加锁
     * @param message 要处理的消息
     */
    private void processMessage(KafkaMessageParams<?> message) {
        if (messageTraceService.consumeSuccess(message.getId())) {
            return;
        }
        // 根据业务类型处理不同的消息
        KafkaBizType type = KafkaBizType.ofCode(message.getBizType());
        switch (type) {
            case ORDER_CREATE -> processOrderCreateMessage(message);
            case USER_REGISTER -> processUserRegisterMessage(message);
            case null, default -> log.warn("收到未知类型的消息，消息ID：{}，业务类型：{}", message.getId(), message.getBizType());
        }
    }

    /**
     * 处理死信消息
     *
     * @param message 死信消息
     */
    private void processDeadLetterMessage(KafkaMessageParams<?> message) {
        log.info("处理死信消息，消息ID：{}，内容：{}", message.getId(), JsonUtil.toJson(message.getMessage()));
        // 实际业务处理逻辑，如记录到数据库等待人工处理
    }

    /**
     * 处理订单创建消息
     *
     * @param message 订单创建消息
     */
    private void processOrderCreateMessage(KafkaMessageParams<?> message) {
        log.info("处理订单创建消息，消息ID：{}，订单信息：{}", message.getId(), JsonUtil.toJson(message.getMessage()));
        // 实际业务处理逻辑...
    }

    /**
     * 处理用户注册消息
     *
     * @param message 用户注册消息
     */
    private void processUserRegisterMessage(KafkaMessageParams<?> message) {
        log.info("处理用户注册消息，消息ID：{}，用户信息：{}", message.getId(), JsonUtil.toJson(message.getMessage()));
        // 实际业务处理逻辑...
    }

    /**
     * 判断是否延迟
     * @param message 消息
     * @return 消息
     */
    private KafkaMessageParams<?> toDelayParams(KafkaMessageParams<?> message) {
        KafkaMessageParams<?> params = MqUtil.receiveToParams(message);
        if (params == null) {
            return null;
        }
        long delayTime = params.getDelay();
        // 过期的消息 舍弃掉
        if (delayTime <= 0L || delayTime < System.currentTimeMillis()) {
            log.warn("delayTime[{}] 异常, 抛弃异常Kafka消息: {}", delayTime, message);
            return null;
        }
        // 保存到本地
        params.setId(SnowFlake.geneId() + Constants.AT + delayTime);
        return params;
    }
}
