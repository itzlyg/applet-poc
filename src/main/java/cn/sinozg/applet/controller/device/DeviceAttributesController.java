package cn.sinozg.applet.controller.device;

import cn.sinozg.applet.biz.device.service.DeviceAttributesService;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesCreateRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesPageRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesUpdateRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesPageResponse;
import cn.sinozg.applet.common.annotation.OptLog;
import cn.sinozg.applet.common.core.base.BasePageRequest;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.core.model.ComId;
import cn.sinozg.applet.common.enums.BizType;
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
@RequestMapping("/api/anon/device/attributes")
@Tag(name = "device-attributes-controller", description = "设备属性定义接口")
public class DeviceAttributesController {

    @Resource
    private DeviceAttributesService service;

    /**
     * 新增记录
     * @param request 请求参数
     * @return 是否成功
     */
    @PostMapping("/add")
    @OptLog(bizType = BizType.INSERT)
    @Operation(summary = "新增设备属性定义记录")
    public BaseResponse<String> addDeviceAttributes(@RequestBody @Valid BaseRequest<DeviceAttributesCreateRequest> request) {
        DeviceAttributesCreateRequest params = MsgUtil.params(request);
        service.createInfo(params);
        return MsgUtil.ok();
    }

    /**
     * 删除记录
     * @param request 主键
     * @return 是否成功
     */
    @PostMapping("/delete")
    @OptLog(bizType = BizType.DELETE)
    @Operation(summary = "根据主键删除设备属性定义记录")
    public BaseResponse<String> deleteDeviceAttributes(@RequestBody @Valid BaseRequest<ComId> request) {
        ComId params = MsgUtil.params(request);
        service.deleteInfo(params.getId());
        return MsgUtil.ok();
    }

    /**
     * 查询详情
     * @param request 主键
     * @return 记录信息
     */
    @PostMapping("/detail")
    @Operation(summary = "查询设备属性定义记录")
    public BaseResponse<DeviceAttributesInfoResponse> detailOfDeviceAttributes(@RequestBody @Valid BaseRequest<ComId> request) {
        ComId params = MsgUtil.params(request);
        DeviceAttributesInfoResponse entity = service.getInfoById(params.getId());
        return MsgUtil.ok(entity);
    }

    /**
     * 更新记录
     * @param request 参数
     * @return 是否成功
     */
    @PostMapping("/update")
    @OptLog(bizType = BizType.UPDATE)
    @Operation(summary = "修改设备属性定义记录")
    public BaseResponse<String> updateDeviceAttributes(@RequestBody @Valid BaseRequest<DeviceAttributesUpdateRequest> request) {
        DeviceAttributesUpdateRequest params = MsgUtil.params(request);
        service.updateInfo(params);
        return MsgUtil.ok();
    }

    /**
     * 分页查询信息
     * @param request 查询参数
     * @return 分页记录
     */
    @PostMapping("/page_list")
    @Operation(summary = "查询设备属性定义分页列表")
    public BasePageResponse<List<DeviceAttributesPageResponse>> pageOfDeviceAttributes(@RequestBody @Valid BasePageRequest<DeviceAttributesPageRequest> request) {
        DeviceAttributesPageRequest params = MsgUtil.params(request);
        return service.pageInfo(request.getPage(), params);
    }
}
