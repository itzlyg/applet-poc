package cn.sinozg.applet.biz.access.vo.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 *
 * @author xieyubin
 * @since 2026-11-11 13:35:38
 */
@Data
public class MfaCodeRequest {

    private String userId;

    @NotNull(message = "验证码不能为空！")
    private int code;
}
