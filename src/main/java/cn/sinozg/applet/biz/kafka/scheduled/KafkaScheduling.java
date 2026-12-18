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

package cn.sinozg.applet.biz.kafka.scheduled;

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.common.utils.AppletUtil;
import jakarta.annotation.Resource;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.TopicPartition;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 *
 * @author xieyubin
 * @since 2026-12-16 15:30:35
 */
@Slf4j
@Component
public class KafkaScheduling {

    private static final String SOURCE_TOPIC = "source_topic";
    private static final String TARGET_TOPIC = "backlog_topic";
    private static final String CONSUMER_GROUP = "backlog_migrate_group";
    private static final String CLIENT_ID_SUFFIX = "migrate-service";

    @Resource
    private KafkaTemplate<String, KafkaMessageEntity> kafkaTemplate;

    @Resource
    private ConsumerFactory<String, KafkaMessageEntity> consumerFactory;
    /**
     * 迁移积压消息 一分钟
     */
    @Scheduled(fixedRate = 600000)
    public void migrateBacklogMessages() {
        log.info("开始迁移积压消息，源主题：{}，目标主题：{}", SOURCE_TOPIC, TARGET_TOPIC);
        // 创建临时消费者
        try (KafkaConsumer<String, KafkaMessageEntity> consumer =
                     (KafkaConsumer<String, KafkaMessageEntity>) consumerFactory.createConsumer(CONSUMER_GROUP, CLIENT_ID_SUFFIX)) {
            // 订阅源主题
            consumer.subscribe(Collections.singleton(SOURCE_TOPIC));
            // 触发分区分配
            while (consumer.assignment().isEmpty()) {
                consumer.poll(Duration.ofMillis(1000));
            }
            // 获取当前已分配分区
            Set<TopicPartition> partitions = consumer.assignment();
            // 获取迁移启动时各分区的末尾偏移量，作为本次迁移的截止位置
            Map<TopicPartition, Long> endOffsets = consumer.endOffsets(partitions);
            // 从各分区最早的偏移量开始消费
            consumer.seekToBeginning(partitions);
            while (true) {
                // 检查所有分区是否已经到达迁移截止位置
                boolean finished = partitions.stream()
                        .allMatch(partition -> consumer.position(partition) >= endOffsets.get(partition));
                if (finished) {
                    break;
                }
                ConsumerRecords<String, KafkaMessageEntity> records = consumer.poll(Duration.ofMillis(1000));
                // 暂时没有消息时继续等待，不提前结束迁移
                if (records.isEmpty()) {
                    continue;
                }
                // 批量发送
                List<CompletableFuture<SendResult<String, KafkaMessageEntity>>> futures = new ArrayList<>(records.count());
                // 批量发送到目标主题
                for (ConsumerRecord<String, KafkaMessageEntity> record : records) {
                    futures.add(kafkaTemplate.send(new ProducerRecord<>(TARGET_TOPIC, record.key(), record.value())));
                }
                // 等待本批次所有消息发送完成
                CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();
                log.info("已迁移消息：{}条", futures.size());
                // 手动提交偏移量
                consumer.commitSync();
                // 控制迁移速度，避免影响正常业务
                AppletUtil.sleep(100);
            }
        } catch (Exception e) {
            log.error("迁移积压消息失败", e);
            throw new IllegalStateException("迁移积压消息失败", e);
        }

        log.info("积压消息迁移完成");
    }
}
