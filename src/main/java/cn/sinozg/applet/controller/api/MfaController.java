package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.access.service.MfaService;
import cn.sinozg.applet.biz.access.vo.request.MfaCodeRequest;
import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.utils.MsgUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author xieyubin
 * @since 2026-11-11 13:25:10
 */
@RestController
@RequestMapping("/api/mfa")
@Tag(name = "mfa接口", description = "mfa接口")
public class MfaController {

    @Resource
    private MfaService mfaService;

    @PostMapping(value = "/status")
    @Operation(summary = "二次验证的状态")
    public BaseResponse<Boolean> status(@RequestBody @Valid BaseRequest<String> request) {
        boolean status = mfaService.mfaStatus();
        return MsgUtil.ok(status);
    }

    @PostMapping(value = "/qrCode")
    @Operation(summary = "验证码")
    public BaseResponse<String> qrCode(@RequestBody @Valid BaseRequest<String> request) {
        String qrCode = mfaService.userQrCode();
        return MsgUtil.ok(qrCode);
    }

    @PostMapping(value = "/setting")
    @Operation(summary = "添加后再次验证")
    public BaseResponse<String> setting(@RequestBody @Valid BaseRequest<MfaCodeRequest> request) {
        MfaCodeRequest params = MsgUtil.params(request);
        mfaService.setting(params.getCode());
        return MsgUtil.ok();
    }

    @PostMapping(value = "/verify")
    @Operation(summary = "验证")
    public BaseResponse<String> verifyCode(@RequestBody @Valid BaseRequest<MfaCodeRequest> request) {
        MfaCodeRequest params = MsgUtil.params(request);
        mfaService.checkCode(params.getUserId(), params.getCode());
        return MsgUtil.ok();
    }

    @PostMapping(value = "/close")
    @Operation(summary = "关闭MFA")
    public BaseResponse<String> close(@RequestBody @Valid BaseRequest<String> request) {
        mfaService.close();
        return MsgUtil.ok();
    }
}
