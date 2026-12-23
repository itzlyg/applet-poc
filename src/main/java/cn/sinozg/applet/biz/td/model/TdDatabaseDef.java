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

package cn.sinozg.applet.biz.td.model;

import cn.sinozg.applet.biz.td.core.TdIdentifierValidator;
import cn.sinozg.applet.common.exception.AppException;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;

/**
 * TDengine 数据库创建定义模型。<p>
 * 封装库名、数据保留天数与时间戳精度，构造时完成白名单与范围校验。
 *
 * @param dbName    数据库名称。
 * @param keepDays  数据保留天数（可为 {@code null}，为空则沿用服务端默认策略）。
 * @param precision 时间戳精度（可为 {@code null}，支持 {@code ms}、{@code us}、{@code ns}）。
 * @author xieyubin
 * @since 2026-12-22 17:44:37
 */
public record TdDatabaseDef(String dbName, Integer keepDays, String precision) {
    /**
     * 构造数据库定义对象。
     *
     * @param dbName    数据库名
     * @param keepDays  数据保留天数
     * @param precision 时间戳精度
     * @throws AppException 参数非法时抛出
     */
    public TdDatabaseDef(String dbName, Integer keepDays, String precision) {
        this.dbName = TdIdentifierValidator.requireValidIdentifier(dbName, "dbName");
        if (keepDays != null && keepDays <= 0) {
            throw new IllegalArgumentException("keepDays 必须大于 0: " + keepDays);
        }
        String normalizedPrecision = StringUtils.trimToNull(precision);
        if (StringUtils.isNotBlank(normalizedPrecision)
                && !Strings.CI.equalsAny(normalizedPrecision, "ms", "us", "ns")) {
            throw new AppException("不支持的 TDengine 时间戳精度: " + precision);
        }
        this.keepDays = keepDays;
        this.precision = normalizedPrecision;
    }
}
