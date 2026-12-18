package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2024-12-05 21:37:11
 */
@Data
public class LoginCodeRequest {

    @NotBlank(message = "ID不能为空！")
    @Schema(description = "验证码id")
    private String uid;

    @Schema(description = "验证码")
    private String code;
}
