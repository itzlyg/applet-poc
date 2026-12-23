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

package cn.sinozg.applet.biz.td.dto;

import java.time.Instant;
import lombok.Data;

/**
 *
 * @author xieyubin
 * @since 2026-12-23 12:03:46
 */
@Data
public class MetersListRequest {

    private Integer groupId;

    private String location;

    private Instant startTs;

    private Instant endTs;

    /** 测试直接用 mp查询 **/
    private Boolean lambda;
}
