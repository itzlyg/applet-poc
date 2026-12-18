package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.core.model.LoginUserVo;
import cn.sinozg.applet.common.core.model.UserAgentInfo;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.JsonUtil;
import cn.sinozg.applet.common.utils.MsgUtil;
import cn.sinozg.applet.common.utils.OsUtil;
import cn.sinozg.applet.common.utils.UserUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 前端控制器
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Slf4j
@RestController
@Tag(name = "open-api-test-controller", description = "授权客户端接口")
public class OpenApiTestController {

    @PostMapping("/api/anon/addClient")
    @Operation(summary = "新增授权客户端记录")
    public BaseResponse<String> test(@RequestBody @Valid BaseRequest<String> params, HttpServletRequest request) {
        UserAgentInfo userAgent = OsUtil.userAgent(request);
        String ip = OsUtil.getIpAddr(request);
        log.info("ip : {},userAgent : {}, {}", ip, userAgent.getBrowser(), userAgent.getPlatform());
        return MsgUtil.ok();
    }

    @PostMapping("/openApi/auth/test")
    @Operation(summary = "OPEN API 接口测试")
    public BaseResponse<String> test(@RequestBody @Valid BaseRequest<String> request) {
        String params = MsgUtil.params(request);
        if (StringUtils.isNotBlank(params)) {
            throw new AppException("BIZ000100103", 5);
        }
        LoginUserVo info = UserUtil.user();
        if (info == null) {
            log.error("没有对应的用户");
        } else {
            log.info("用户信息为：{}", JsonUtil.toJson(info));
        }
        return MsgUtil.ok();
    }
}
