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

package cn.sinozg.applet.biz.kafka.vo.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 *
 * @author xieyubin
 * @since 2026-12-15 23:04:42
 */
@Data
public class KafkaSendRequest {
    /**
     * 消息内容
     */
    @NotBlank(message = "消息内容 不能为空！")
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
     * 扩展字段，用于存储额外信息
     */
    private String extra;
}
