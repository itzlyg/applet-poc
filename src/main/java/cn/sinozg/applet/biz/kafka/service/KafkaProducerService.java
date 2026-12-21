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

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaResult;
import java.util.List;

/**
 *
 * @author xieyubin
 * @since 2026-12-15 22:50:20
 */
public interface KafkaProducerService {

    <T> KafkaResult send(T params, String topic);

    <T> KafkaResult send(T params, String topic, Long delay);

    <T> KafkaResult send(KafkaMessageParams<T> params);

    <T> List<KafkaResult> send(List<T> ts, String topic, Long delay);

    <T> List<KafkaResult> send(List<KafkaMessageParams<T>> list, String topic);

    <T> List<KafkaResult> send(List<KafkaMessageParams<T>> list, String topic, boolean transactional);

    /**
     * 重试的方式发送消息
     * @param params 参数
     * @param retry 重试次数
     * @return 是否成功
     */
    boolean sendMessage(KafkaMessageParams<?> params, int retry);
}
