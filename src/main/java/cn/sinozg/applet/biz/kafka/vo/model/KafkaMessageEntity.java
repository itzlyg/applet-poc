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

import java.time.LocalDateTime;
import lombok.Data;

/**
 *
 * @author xieyubin
 * @since 2026-12-15 21:37:39
 */
@Data
public class KafkaMessageEntity {
    /**
     * 消息ID
     */
    private String messageId;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 业务类型
     */
    private String bizType;

    /**
     * 业务ID，用于分区策略
     */
    private String bizId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 扩展字段，用于存储额外信息
     */
    private String extra;
}
