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

package cn.sinozg.applet.biz.td.entity;

import cn.sinozg.applet.biz.td.annotation.TdFieldTags;
import cn.sinozg.applet.biz.td.core.TdBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

/**
 *
 * @author xieyubin
 * @since 2026-12-23 11:54:29
 */
@Getter
@Setter
@FieldNameConstants
@TableName("ts_device_meters")
public class TsDeviceMeters extends TdBaseEntity {

    /**
     * 电压。
     */
    @TdFieldTags
    private int voltage;

    /**
     * 电流。
     */
    @TdFieldTags
    private float current;

    /**
     * 。
     */
    @TdFieldTags
    private float phase;

    /**
     * 分组id。
     */
    @TdFieldTags(tag = true)
    private int groupId;

    /** 位置 */
    @TdFieldTags(length = 24, tag = true)
    private String location;
}
