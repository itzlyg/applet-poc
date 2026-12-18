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

package cn.sinozg.applet.biz.kafka.enums;

import lombok.Getter;

/**
 *
 * @author xieyubin
 * @since 2026-12-15 22:54:57
 */
@Getter
public enum KafkaBizType {
    ORDER_CREATE("01", "订单创建"),
    USER_REGISTER("02", "用户注册"),
    DEAD_LETTER("11", "死信队列")
    ;

    private final String code;

    private final String desc;

    KafkaBizType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static KafkaBizType ofCode(String code) {
        for (KafkaBizType type : KafkaBizType.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
