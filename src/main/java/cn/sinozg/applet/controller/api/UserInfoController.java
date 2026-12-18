package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.core.model.LoginUserVo;
import cn.sinozg.applet.common.service.FrameworkUserService;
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
 * 用户信息相关
 * @author xieyubin
 * @since 2024-05-13 17:41:14
 */
@RestController
@RequestMapping("/api/user")
@Tag(name = "用户信息", description = "用户信息表接口")
public class UserInfoController {

    @Resource
    private FrameworkUserService frameworkUserService;

    @PostMapping("/info")
    @Operation(summary = "用户信息")
    public BaseResponse<LoginUserVo> userInfo(@RequestBody @Valid BaseRequest<String> request) {
        LoginUserVo user = frameworkUserService.userInfo();
        return MsgUtil.ok(user);
    }
}
