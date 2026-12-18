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

/**
 *
 * @author xieyubin
 * @since 2026-12-16 22:06:58
 */
public record KafkaSendResult (String topic, String messageId, String type) {

    public static KafkaSendResult of (String topic, String messageId, String type) {
        return new KafkaSendResult(topic, messageId, type);
    }

    public static KafkaSendResult of (String topic, String messageId, boolean partition) {
        return new KafkaSendResult(topic, messageId, partition ? "分区" : "普通");
    }

}
