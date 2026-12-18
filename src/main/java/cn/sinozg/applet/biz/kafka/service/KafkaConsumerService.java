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

package cn.sinozg.applet.biz.kafka.service;

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import java.util.List;
import org.springframework.kafka.support.Acknowledgment;

/**
 *
 * @author xieyubin
 * @since 2026-12-15 22:51:35
 */
public interface KafkaConsumerService {

    void consumeNormalMessage(KafkaMessageEntity record, Acknowledgment ack, String topic, int partition, long offset);

    void consumePartitionMessage(KafkaMessageEntity record, Acknowledgment ack,
                                 String topic, int partition, long offset);

    void consumeTransactionalMessage(List<KafkaMessageEntity> records, Acknowledgment ack,
                                      List<String> topics, List<Integer> partitions, List<Long> offsets);

    void consumeDeadLetterMessage(KafkaMessageEntity record, Acknowledgment ack, String topic, int partition, long offset);
}
