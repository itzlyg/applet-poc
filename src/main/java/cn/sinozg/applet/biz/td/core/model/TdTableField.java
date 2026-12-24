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

package cn.sinozg.applet.biz.td.core.model;


import cn.sinozg.applet.biz.td.core.DbDataType;
import cn.sinozg.applet.biz.td.core.TdFieldTags;

/**
 * 字段详情
 * @author xieyubin
 * @since 2026-12-22 19:36:23
 */
public record TdTableField(String name, DbDataType type, int length, int precision, int scale) {

    /**
     * 字段信息
     * @param name 名称
     * @param type 类型
     * @return 字段
     */
    public static TdTableField of(String name, DbDataType type) {
        return of(name, type, -1, null);
    }

    /**
     * 字段信息
     * @param name 名称
     * @param type 类型
     * @param length 长度
     * @param tft 注解配置
     * @return 字段
     */
    public static TdTableField of(String name, DbDataType type, int length, TdFieldTags tft) {
        int precision = 0;
        int scale = 0;
        if (type == DbDataType.DECIMAL && tft != null) {
            precision = tft.precision();
            scale = tft.scale();
        }
        return new TdTableField(name, type, length, precision, scale);
    }

    /**
     * 字符串 默认50
     * @param name 名称
     * @return 字符串
     */
    public static TdTableField string(String name) {
        return string(name, 50);
    }

    /**
     * 字符串
     * @param name 名称
     * @param length 长度
     * @return 字符串
     */
    public static TdTableField string(String name, int length) {
        return of(name, DbDataType.STRING, length, null);
    }
}
