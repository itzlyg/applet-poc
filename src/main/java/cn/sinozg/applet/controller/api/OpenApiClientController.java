package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.access.service.OpenApiClientService;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientCreateRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientPageRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientUpdateRequest;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientInfoResponse;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientPageResponse;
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
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 前端控制器
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@RestController
@RequestMapping("/api/auth/open_api_client")
@Tag(name = "open-api-client-controller", description = "授权客户端接口")
public class OpenApiClientController {

    @Resource
    private OpenApiClientService service;

    /**
     * 新增记录
     * @param request 请求参数
     * @return 是否成功
     */
    @PostMapping("/add")
    @Operation(summary = "新增授权客户端记录")
    public BaseResponse<String> addOpenApiClient(@RequestBody @Valid BaseRequest<OpenApiClientCreateRequest> request) {
        OpenApiClientCreateRequest params = MsgUtil.params(request);
        service.createInfo(params);
        return MsgUtil.ok();
    }

    /**
     * 删除记录
     * @param request 主键
     * @return 是否成功
     */
    @PostMapping("/delete")
    @Operation(summary = "根据主键删除授权客户端记录")
    public BaseResponse<String> deleteOpenApiClient(@RequestBody @Valid BaseRequest<ComId> request) {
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
    @Operation(summary = "查询授权客户端记录")
    public BaseResponse<OpenApiClientInfoResponse> detailOfOpenApiClient(@RequestBody @Valid BaseRequest<ComId> request) {
        ComId params = MsgUtil.params(request);
        OpenApiClientInfoResponse entity = service.getInfoById(params.getId());
        return MsgUtil.ok(entity);
    }

    /**
     * 更新记录
     * @param request 参数
     * @return 是否成功
     */
    @PostMapping("/update")
    @Operation(summary = "修改授权客户端记录")
    public BaseResponse<String> updateOpenApiClient(@RequestBody @Valid BaseRequest<OpenApiClientUpdateRequest> request) {
        OpenApiClientUpdateRequest params = MsgUtil.params(request);
        service.updateInfo(params);
        return MsgUtil.ok();
    }

    /**
     * 分页查询信息
     * @param request 查询参数
     * @return 分页记录
     */
    @PostMapping("/page_list")
    @Operation(summary = "查询授权客户端分页列表")
    public BasePageResponse<List<OpenApiClientPageResponse>> pageOfOpenApiClient(@RequestBody @Valid BasePageRequest<OpenApiClientPageRequest> request) {
        OpenApiClientPageRequest params = MsgUtil.params(request);
        return service.pageInfo(request.getPage(), params);
    }
}
