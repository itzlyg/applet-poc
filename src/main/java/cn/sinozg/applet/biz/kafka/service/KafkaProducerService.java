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
import cn.sinozg.applet.biz.kafka.vo.model.KafkaTransactionalParams;
import java.util.List;

/**
 *
 * @author xieyubin
 * @since 2026-12-15 22:50:20
 */
public interface KafkaProducerService {
    /**
     * 发送普通、分区消息
     * @param topic 主题名称
     * @param message 消息实体
     * @param partition 分区
     */
    void sendMessage(String topic, KafkaMessageEntity message, boolean partition);

    /**
     * 模拟消息发送 多个消息的事物
     * @param list 集合
     */
    void sendTransactionalMessage(List<KafkaTransactionalParams> list);
}
