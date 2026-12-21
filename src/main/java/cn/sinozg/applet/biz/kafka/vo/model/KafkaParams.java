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
 * @since 2026-12-20 14:03:23
 */
public record KafkaParams(String topic, String bizId, String bizType, Long delay) {

    public static KafkaParams of(String topic) {
        return of(topic, null);
    }

    public static KafkaParams ofBiz(String topic, String bizId) {
        return of(topic, bizId, null, null);
    }

    public static KafkaParams of(String topic, Long delay) {
        return of(topic, null, null, delay);
    }

    public static KafkaParams of(String topic, String bizId, String bizType, Long delay) {
        return new KafkaParams(topic, bizId, bizType, delay);
    }
}
