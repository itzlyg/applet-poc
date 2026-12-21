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

import cn.sinozg.applet.biz.kafka.vo.request.KafkaSendRequest;
import cn.sinozg.applet.biz.kafka.vo.response.KafkaTopicDetailResponse;
import java.util.List;

/**
 *
 * @author xieyubin
 * @since 2026-12-16 21:03:20
 */
public interface KafkaService {

    List<String> topicList();

    List<KafkaTopicDetailResponse> topicDetail(String topic);

    void sendDelayMessage(KafkaSendRequest request);

    String sendMessage(KafkaSendRequest params, String bizId, boolean partition);

    String sendTransactionalMessage(KafkaSendRequest params);
}
