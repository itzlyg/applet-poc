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

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.Data;

/**
 * 批量插入时候的参数<p/>
 * 按照子表、TAG、数据分层的数据
 * @author xieyubin
 * @since 2026-12-23 13:20:48
 */
@Data
public class TdInsertBatchParams<T> {

    @Schema(description = "子表名称")
    private String subTable;

    @Schema(description = "同一批次的TAG")
    private T tag;

    @Schema(description = "列的值")
    private List<T> values;
}
