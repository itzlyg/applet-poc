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

package cn.sinozg.applet.biz.kafka.config;

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.kafka.clients.producer.Partitioner;
import org.apache.kafka.common.Cluster;
import org.apache.kafka.common.InvalidRecordException;
import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.utils.Utils;

/**
 * 自定义Kafka分区策略
 * 根据业务ID将消息发送到指定分区，确保相同业务ID的消息在同一分区
 * @author xieyubin
 * @since 2026-12-15 21:42:42
 */
@Slf4j
public class BusinessIdPartitioner implements Partitioner {
    /**
     * 计算分区号
     *
     * @param topic 主题名称
     * @param key 消息键
     * @param keyBytes 消息键的字节数组
     * @param value 消息值
     * @param valueBytes 消息值的字节数组
     * @param cluster Kafka集群信息
     * @return 分区号
     */
    @Override
    public int partition(String topic, Object key, byte[] keyBytes, Object value, byte[] valueBytes, Cluster cluster) {
        // 获取主题的所有分区
        List<PartitionInfo> partitions = cluster.partitionsForTopic(topic);
        int numPartitions = partitions.size();
        if (!(value instanceof KafkaMessageParams<?> me)) {
            throw new InvalidRecordException("消息必须是KafkaMessageEntity类型");
        }
        String bizId = me.getBizId();
        // 如果业务ID为空，使用默认分区策略
        if (StringUtils.isBlank(bizId)) {
            if (keyBytes == null) {
                // 使用随机分区
                return Utils.toPositive(Utils.murmur2(valueBytes)) % numPartitions;
            } else {
                // 使用key计算分区
                return Utils.toPositive(Utils.murmur2(keyBytes)) % numPartitions;
            }
        }
        // 根据业务ID计算分区，确保相同业务ID的消息在同一分区
        return Math.abs(bizId.hashCode()) % numPartitions;
    }

    /**
     * 关闭分区器
     */
    @Override
    public void close() {
        // 关闭资源（如果有的话）
        log.info("分区关闭资源...");
    }

    /**
     * 配置分区器
     *
     * @param configs 配置参数
     */
    @Override
    public void configure(Map<String, ?> configs) {
        // 读取配置参数（如果有的话）
        log.info("读取配置参数...");
    }
}
