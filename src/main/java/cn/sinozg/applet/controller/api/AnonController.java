package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.system.service.PwdUserLoginService;
import cn.sinozg.applet.biz.system.vo.request.PasswordLoginRequest;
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
 * 不需要授权的接口信息
 * @author xieyubin
 * @since 2023-11-09 17:23:11
 */
@RestController
@RequestMapping("/api/anon")
@Tag(name = "非授权接口", description = "不需要授权的接口信息")
public class AnonController {

    @Resource
    private PwdUserLoginService pwdUserLoginService;

    /**
     * 登录方法
     * @param request 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    @Operation(summary = "账号密码登录")
    public BaseResponse<String> login(@RequestBody @Valid BaseRequest<PasswordLoginRequest> request) {
        PasswordLoginRequest params = MsgUtil.params(request);
        pwdUserLoginService.passwordLogin(params.getUserName(), params.getPassword(), params);
        return MsgUtil.ok();
    }
}
