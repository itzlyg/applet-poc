package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.explore.service.PushInfoService;
import cn.sinozg.applet.biz.explore.service.PushLogService;
import cn.sinozg.applet.biz.explore.vo.request.PushInfoCreateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushInfoUpdateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushLogCreateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushLogQueryRequest;
import cn.sinozg.applet.biz.explore.vo.response.PushLogListResponse;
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
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 前端控制器
 * @author xieyubin
 * @since 2026-12-18 16:07:26
 */
@RestController
@RequestMapping("/api/anon/push")
@Tag(name = "push-log-controller", description = "推送相关信息接口")
public class PushController {

    @Resource
    private PushLogService pushLogService;

    @Resource
    private PushInfoService pushInfoService;

    /**
     * 新增推送信息
     * @param request 参数
     * @return 是否成功
     */
    @PostMapping("/infoAdd")
    @OptLog(bizType = BizType.INSERT)
    @Operation(summary = "新增推送信息")
    public BaseResponse<String> createPushInfo(@RequestBody @Valid BaseRequest<PushInfoCreateRequest> request) {
        PushInfoCreateRequest params = MsgUtil.params(request);
        pushInfoService.createInfo(params);
        return MsgUtil.ok();
    }

    /**
     * 更新记录
     * @param request 参数
     * @return 是否成功
     */
    @PostMapping("/infoUpdate")
    @OptLog(bizType = BizType.UPDATE)
    @Operation(summary = "修改推送信息")
    public BaseResponse<String> updatePushInfo(@RequestBody @Valid BaseRequest<PushInfoUpdateRequest> request) {
        PushInfoUpdateRequest params = MsgUtil.params(request);
        pushInfoService.updateInfo(params);
        return MsgUtil.ok();
    }

    @PostMapping("/infoDelete")
    @OptLog(bizType = BizType.DELETE)
    @Operation(summary = "删除推送信息")
    public BaseResponse<String> deletePushInfo(@RequestBody @Valid BaseRequest<ComId> request) {
        ComId params = MsgUtil.params(request);
        pushInfoService.deleteInfo(params.getId());
        return MsgUtil.ok();
    }

    /**
     * 新增记录
     * @param request 请求参数
     * @return 是否成功
     */
    @PostMapping("/logAdd")
    @Operation(summary = "新增推送日志记录")
    public BaseResponse<String> addPushLog(@RequestBody @Valid BaseRequest<PushLogCreateRequest> request) {
        PushLogCreateRequest params = MsgUtil.params(request);
        pushLogService.saveLog(params);
        return MsgUtil.ok();
    }

    @PostMapping("/logList")
    @Operation(summary = "查询推送日志列表")
    public BaseResponse<List<PushLogListResponse>> listOfPushLog(@RequestBody @Valid BaseRequest<PushLogQueryRequest> request) {
        PushLogQueryRequest params = MsgUtil.params(request);
        List<PushLogListResponse> list = pushLogService.queryList(params);
        return MsgUtil.ok(list);
    }

    /**
     * 分页查询信息
     * @param request 查询参数
     * @return 分页记录
     */
    @PostMapping("/logPageList")
    @Operation(summary = "查询推送日志分页列表")
    public BasePageResponse<List<PushLogListResponse>> pageOfPushLog(@RequestBody @Valid BasePageRequest<PushLogQueryRequest> request) {
        PushLogQueryRequest params = MsgUtil.params(request);
        return pushLogService.pageInfo(request.getPage(), params);
    }
}
