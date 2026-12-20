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

package cn.sinozg.applet.biz.kafka.vo.model;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;

/**
 * Kafka消息的 包装类
 * @author xieyubin
 * @since 2026-12-19 20:46:01
 */
@Data
public class KafkaMessageParams<T> {
    /** 存储 */
    private String id;

    /** topic **/
    private String topic;

    /** 延迟时间 毫秒 */
    private long delay;

    /** 业务ID 用于分区 */
    private String bizId;

    /** 业务类型 */
    private String bizType;

    /** 租户id */
    private String tenantId;

    /** token */
    private String token;

    /** 用户id */
    private String uid;

    /** 要发送的消息 */
    @JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
    private T message;
}
