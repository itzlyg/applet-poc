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
 * TDengine 子表创建定义模型<p>
 * 封装子表名、所属超级表名及按序排列的 TAG 值列表，构造时完成校验。
 *
 * @param stableName     所属超级表名称。
 * @param childTableName 子表名称。
 * @param tagValues      TAG 值列表（不可变视图）。
 * @author xieyubin
 * @since 2026-12-22 17:48:30
 */
public record TdChildTableDef(String childTableName, String stableName, List<Object> tagValues) {
    /**
     * 构造子表定义对象。
     *
     * @param childTableName 子表名
     * @param stableName     超级表名
     * @param tagValues      TAG 值列表（不能为空，顺序需与超级表 TAG 声明一致）
     * @throws AppException 表名非法或 TAG 值列表为空时抛出
     */
    public TdChildTableDef(String childTableName, String stableName, List<Object> tagValues) {
        this.childTableName = TdIdentifierValidator.requireValidIdentifier(childTableName, "childTableName");
        this.stableName = TdIdentifierValidator.requireValidIdentifier(stableName, "stableName");
        if (CollectionUtils.isEmpty(tagValues)) {
            throw new AppException("创建子表必须提供 TAG 值: " + childTableName);
        }
        this.tagValues = Collections.unmodifiableList(tagValues);
    }
}
