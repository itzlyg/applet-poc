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

import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.Data;

/**
 * 表信息缓存对象
 * @author xieyubin
 * @since 2026-12-22 22:29:25
 */
@Data
public class TdTableInfo {

    /** 超级表 */
    private String superTable;

    /** 全部字段 */
    private Map<String, TdTableField> fieldMap;

    /** TAG字段 */
    private List<TdTableField> tagFields;

    /** 列字段 */
    private List<TdTableField> columnFields;

    public TdTableInfo(String superTable, Map<String, TdTableField> fieldMap, Map<Boolean, List<TdTableField>> tagColumn) {
        this.superTable = superTable;
        this.fieldMap = fieldMap;
        this.columnFields = Collections.unmodifiableList(tagColumn.get(false));
        this.tagFields = Collections.unmodifiableList(tagColumn.get(true));
    }
}
