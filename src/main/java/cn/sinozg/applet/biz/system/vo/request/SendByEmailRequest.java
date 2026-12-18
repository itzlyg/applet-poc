package cn.sinozg.applet.biz.system.vo.request;

import cn.sinozg.applet.common.annotation.Regex;
import cn.sinozg.applet.common.enums.RegexType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 
 * @author xieyubin
 * @since 2024-12-11 20:29:55
 */
@Data
public class SendByEmailRequest {

    @Schema(description = "邮件")
    @Regex(type = RegexType.EMAIL, message = "邮件格式错误！")
    private String email;
}
