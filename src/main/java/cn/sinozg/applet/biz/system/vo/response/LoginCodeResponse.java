package cn.sinozg.applet.biz.system.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2024-12-05 21:31:11
 */
@Data
public class LoginCodeResponse {

    @Schema(description = "验证码id")
    private String codeId;

    @Schema(description = "验证码 base64")
    private String code;
}
