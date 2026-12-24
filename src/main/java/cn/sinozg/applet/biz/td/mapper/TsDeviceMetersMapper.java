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

package cn.sinozg.applet.biz.td.mapper;

import cn.sinozg.applet.biz.td.core.model.TdInsertBatchParams;
import cn.sinozg.applet.biz.td.dto.MetersListRequest;
import cn.sinozg.applet.biz.td.entity.TsDeviceMeters;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 *
 * @author xieyubin
 * @since 2026-12-23 11:55:17
 */
public interface TsDeviceMetersMapper extends BaseMapper<TsDeviceMeters> {

    int insertSubBatch(@Param("list") List<TdInsertBatchParams<TsDeviceMeters>> params);

    TsDeviceMeters subTableTags(@Param("tableName") String subTableName);

    List<TsDeviceMeters> metersList(@Param("p") MetersListRequest params);

    IPage<TsDeviceMeters> metersPage(Page<TsDeviceMeters> page, @Param("p") MetersListRequest params);
}
