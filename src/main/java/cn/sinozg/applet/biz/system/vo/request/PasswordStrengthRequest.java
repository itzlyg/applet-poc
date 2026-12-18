package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 密码强度校验
 * @author xieyubin
 * @since 2023-05-11 23:04:22
 */
@Data
public class PasswordStrengthRequest {
    /** 密码 */
    @Schema(description = "密码")
    @NotBlank(message = "密码不能为空！")
    private String password;
}