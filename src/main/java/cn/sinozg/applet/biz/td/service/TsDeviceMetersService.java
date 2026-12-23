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

package cn.sinozg.applet.biz.td.service;

import cn.sinozg.applet.biz.td.dto.MetersListRequest;
import cn.sinozg.applet.biz.td.entity.TsDeviceMeters;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.util.List;

/**
 *
 * @author xieyubin
 * @since 2026-12-23 12:54:29
 */
public interface TsDeviceMetersService extends IService<TsDeviceMeters> {

    /**
     * 批量新增
     * @return 条数
     */
    int insertBatch();

    /**
     * 查询 使用xml和MP框架分别查询测试
     * @param params 参数
     * @return 集合
     */
    List<TsDeviceMeters> metersList(MetersListRequest params);

    /**
     * 分页查询
     * @param page 分页对象
     * @param params 参数
     * @return 分页信息
     */
    BasePageResponse<List<TsDeviceMeters>> pageInfo(PagingRequest page, MetersListRequest params);

}
