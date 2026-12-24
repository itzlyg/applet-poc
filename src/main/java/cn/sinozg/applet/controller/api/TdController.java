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

package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.td.core.model.TdDescribeInfo;
import cn.sinozg.applet.biz.td.dto.MetersListRequest;
import cn.sinozg.applet.biz.td.entity.TsDeviceMeters;
import cn.sinozg.applet.biz.td.service.TdDdlService;
import cn.sinozg.applet.biz.td.service.TsDeviceMetersService;
import cn.sinozg.applet.common.core.base.BasePageRequest;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.utils.MsgUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author xieyubin
 * @since 2026-12-21 20:32:36
 */
@RestController
@RequestMapping("/api/anon/td")
@Tag(name = "TDengine相关的测试", description = "TDengine相关的测试")
public class TdController {

    @Resource
    private TdDdlService tdDdlService;

    @Resource
    private TsDeviceMetersService tsDeviceMetersService;

    @PostMapping("/version")
    @Operation(summary = "版本")
    public BaseResponse<String> version(@RequestBody @Valid BaseRequest<String> request) {
        String version = tdDdlService.serverVersion();
        return MsgUtil.ok(version);
    }

    @PostMapping("/init")
    @Operation(summary = "初始化")
    public BaseResponse<String> init(@RequestBody @Valid BaseRequest<String> request) {
        tdDdlService.initStable(TsDeviceMeters.class);
        return MsgUtil.ok();
    }

    @PostMapping("/describe")
    @Operation(summary = "数据结构")
    public BaseResponse<List<TdDescribeInfo>> tableDescribe(@RequestBody @Valid BaseRequest<String> request) {
        List<TdDescribeInfo> list = tdDdlService.tableDescribe("ts_device_meters");
        return MsgUtil.ok(list);
    }

    @PostMapping("/insert")
    @Operation(summary = "测试新增数据")
    public BaseResponse<String> db(@RequestBody @Valid BaseRequest<String> request) {
        tsDeviceMetersService.insertBatch();
        return MsgUtil.ok();
    }

    @PostMapping("/list")
    @Operation(summary = "测试集合数据")
    public BaseResponse<List<TsDeviceMeters>> metersList(@RequestBody @Valid BaseRequest<MetersListRequest> request) {
        MetersListRequest params = MsgUtil.params(request);
        List<TsDeviceMeters> list = tsDeviceMetersService.metersList(params);
        return MsgUtil.ok(list);
    }

    @PostMapping("/page")
    @Operation(summary = "测试分页数据")
    public BasePageResponse<List<TsDeviceMeters>> metersPage(@RequestBody @Valid BasePageRequest<MetersListRequest> request) {
        MetersListRequest params = MsgUtil.params(request);
        return tsDeviceMetersService.pageInfo(request.getPage(), params);
    }
}
