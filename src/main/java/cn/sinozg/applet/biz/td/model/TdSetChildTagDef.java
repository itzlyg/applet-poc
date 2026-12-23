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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.Strings;

/**
 * TDengine 子表 TAG 值更新定义对象
 * @author xieyubin
 * @since 2026-12-22 21:02:36
 */
public record TdSetChildTagDef (String childTableName, List<TdSetValue> tags) {

    /**
     * 构造子表 TAG 值更新定义对象。
     *
     * @param childTableName 子表名称
     * @param tags           TAG 映射
     */
    public static TdSetChildTagDef of(String childTableName, Map<TdField, Object> tags) {
        String tableName = TdIdentifierValidator.requireValidIdentifier(childTableName, "childTableName");
        if (MapUtils.isEmpty(tags)) {
            throw new AppException("tags 不能为空");
        }
        List<TdSetValue> normalized = new ArrayList<>();
        for (Map.Entry<TdField, ?> entry : tags.entrySet()) {
            String key = entry.getKey().name();
            TdIdentifierValidator.requireValidIdentifier(key, "tag");
            Object val = Objects.requireNonNull(entry.getValue(), "tagValue 不能为空: " + key);
            if (val instanceof String) {
                val = Strings.CI.replace((String) val, "'", "''");
            }
            normalized.add(new TdSetValue(key, val));
        }
        return new TdSetChildTagDef(tableName, normalized);
    }
}
