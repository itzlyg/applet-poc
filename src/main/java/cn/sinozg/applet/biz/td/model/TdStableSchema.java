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
import java.util.Collections;
import java.util.List;
import org.apache.commons.collections4.CollectionUtils;

/**
 * TDengine 超级表结构定义（Schema）模型。<p>
 * 封装超级表名称、时序列集合与 TAG 集合，作为 {@code BaseTdengineDdlMapper} 的强类型入参载体。
 *
 * @param stableName 超级表名称。
 * @param columns    时序列定义列表（不可变视图）。
 * @param tags       TAG 定义列表（不可变视图）。
 * @author xieyubin
 * @since 2026-12-22 17:33:24
 */
public record TdStableSchema(String stableName, List<String> columns, List<String> tags) {
    /**
     * 构造超级表 Schema 定义对象。
     *
     * @param stableName 超级表名
     * @param columns    时序列定义列表（不能为空）
     * @param tags       TAG 定义列表（不能为空）
     * @throws AppException 表名非法或列/TAG 列表为空时抛出
     */
    public TdStableSchema(String stableName, List<String> columns, List<String> tags) {
        this.stableName = TdIdentifierValidator.requireValidIdentifier(stableName, "stableName");
        if (CollectionUtils.isEmpty(columns)) {
            throw new AppException("超级表至少需要一个列定义: " + stableName);
        }
        if (CollectionUtils.isEmpty(tags)) {
            throw new AppException("超级表至少需要一个 TAG 定义: " + stableName);
        }
        this.columns = Collections.unmodifiableList(columns);
        this.tags = Collections.unmodifiableList(tags);
    }
}
