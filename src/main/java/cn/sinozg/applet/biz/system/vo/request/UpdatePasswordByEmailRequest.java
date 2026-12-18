package cn.sinozg.applet.biz.system.vo.request;

import cn.sinozg.applet.common.annotation.Regex;
import cn.sinozg.applet.common.enums.RegexType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2024-12-11 22:54:11
 */
@Data
public class UpdatePasswordByEmailRequest {

    @Schema(description = "密钥信息")
    @NotBlank(message = "验证信息不能为空！")
    private String key;

    @Schema(description = "邮件")
    @Regex(type = RegexType.EMAIL, message = "邮件格式错误！")
    private String email;

    /** 新密码 */
    @Schema(description = "新密码")
    @NotBlank(message = "新密码不能为空！")
    private String newPassword;

    /** 新密码确认 */
    @Schema(description = "新密码确认")
    @NotBlank(message = "新密码确认不能为空！")
    private String confirmPassword;
}
