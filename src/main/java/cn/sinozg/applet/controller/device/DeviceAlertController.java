package cn.sinozg.applet.controller.device;

import cn.sinozg.applet.biz.device.service.DeviceAlertService;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertNumRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertNumResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertPageResponse;
import cn.sinozg.applet.common.core.base.BasePageRequest;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.core.model.ComId;
import cn.sinozg.applet.common.utils.MsgUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 前端控制器
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@RestController
@RequestMapping("/api/anon/device/alert")
@Tag(name = "device-alert-controller", description = "设备属性告警信息接口")
public class DeviceAlertController {

    @Resource
    private DeviceAlertService service;

    /**
     * 查询详情
     * @param request 主键
     * @return 记录信息
     */
    @PostMapping("/detail")
    @Operation(summary = "查询设备属性告警信息记录")
    public BaseResponse<DeviceAlertInfoResponse> detailOfDeviceAlert(@RequestBody @Valid BaseRequest<ComId> request) {
        ComId params = MsgUtil.params(request);
        DeviceAlertInfoResponse entity = service.getInfoById(params.getId());
        return MsgUtil.ok(entity);
    }

    @PostMapping("/alertNum")
    @Operation(summary = "查询设备告警统计")
    public BaseResponse<DeviceAlertNumResponse> alertNum(@RequestBody @Valid BaseRequest<DeviceAlertNumRequest> request) {
        DeviceAlertNumRequest params = MsgUtil.params(request);
        DeviceAlertNumResponse result = service.alertNum(params);
        return MsgUtil.ok(result);
    }

    /**
     * 分页查询信息
     * @param request 查询参数
     * @return 分页记录
     */
    @PostMapping("/page_list")
    @Operation(summary = "查询设备属性告警信息分页列表")
    public BasePageResponse<List<DeviceAlertPageResponse>> pageOfDeviceAlert(@RequestBody @Valid BasePageRequest<DeviceAlertPageRequest> request) {
        DeviceAlertPageRequest params = MsgUtil.params(request);
        return service.pageInfo(request.getPage(), params);
    }
}
