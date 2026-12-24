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
import lombok.Data;

/**
 * 数据库表信息
 * @author xieyubin
 * @since 2026-12-23 15:50:40
 */
@Data
public class TdDescribeInfo {

    @Schema(description = "字段名称")
    private String field;

    @Schema(description = "字段类型")
    private String type;

    @Schema(description = "字段长度")
    private Integer length;

    @Schema(description = "字段类型说明，例如 TAG")
    private String note;

    @Schema(description = "编码算法")
    private String encode;

    @Schema(description = "压缩算法")
    private String compress;

    @Schema(description = "压缩级别")
    private String level;
}
