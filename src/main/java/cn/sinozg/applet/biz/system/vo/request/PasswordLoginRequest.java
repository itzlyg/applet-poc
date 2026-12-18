package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * 
 * @author xieyubin
 * @since 2023-03-24 13:01:57
 */
@Data
public class PasswordLoginRequest {

    @NotBlank(message = "账号不能为空！")
    @Schema(description = "用户")
    private String userName;
    @NotBlank(message = "密码不能为空！")
    @Schema(description = "密码")
    private String password;
}