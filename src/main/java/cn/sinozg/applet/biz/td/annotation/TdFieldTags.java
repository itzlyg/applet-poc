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

package cn.sinozg.applet.biz.td.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 反射获取tags注解，所有tags属性添加
 * @author xieyubin
 * @since 2026-12-22 16:56:58
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TdFieldTags {

    /**
     * 标注tags的顺序，不标记就按照字段的顺序
     *
     * @return 该tags的顺序
     */
    int sort() default Integer.MAX_VALUE;

    /**
     * 字段长度
     * @return
     */
    int length() default -1;

    /**
     * TAG 或者是字段
     * @return 是都为tag
     */
    boolean tag() default false;

    /**
     * DECIMAL 精度，最大有效数字总位数
     *
     * @return
     */
    int precision() default 18;

    /**
     * DECIMAL 小数位数
     *
     * @return
     */
    int scale() default 4;
}
