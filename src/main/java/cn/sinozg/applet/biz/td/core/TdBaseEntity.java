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

package cn.sinozg.applet.biz.td.core;

import cn.sinozg.applet.biz.td.annotation.TdFieldTags;
import cn.sinozg.applet.common.utils.DateUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * 时序数据库基类
 * @author xieyubin
 * @since 2026-12-23 13:41:05
 */
@Getter
@Setter
public abstract class TdBaseEntity {

    /** 目标子表名称 */
    @TableField(exist = false)
    @Schema(description = "目标子表名称")
    private String subTable;

    @JsonIgnore
    @TableField(exist = false)
    @Schema(description = "数字时间")
    private long tsInt;

    @TdFieldTags(sort = 0)
    @Schema(description = "时间戳")
    private LocalDateTime ts;

    public long getTsInt() {
        return DateUtil.epochMilli(ts);
    }
}
