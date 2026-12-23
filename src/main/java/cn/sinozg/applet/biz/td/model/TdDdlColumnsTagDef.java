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
 * TDengine 超级表批量新增 时序列或者 TAG 定义模型。<p>
 * 封装目标超级表名称与待新增的时序列或者 TAG 集合，构造时完成表名与非空校验。
 *
 * @param stableName 目标超级表名称。
 * @param names      待新增的时序列 TAG 定义列表
 * @author xieyubin
 * @since 2026-12-22 20:13:47
 */
public record TdDdlColumnsTagDef(String stableName, List<String> names) {
    /**
     * 构造超级表批量新增列定义对象。
     *
     * @param stableName 超级表名
     * @param names      待新增的列定义列表 TAG（不能为空）
     * @throws AppException 表名非法或列列表为空时抛出
     */
    public TdDdlColumnsTagDef(String stableName, List<String> names) {
        this.stableName = TdIdentifierValidator.requireValidIdentifier(stableName, "stableName");
        if (CollectionUtils.isEmpty(names)) {
            throw new AppException("待新增的列定义列表不能为空: " + stableName);
        }
        this.names = Collections.unmodifiableList(names);
    }
}
