package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * 获取用户的菜单信息
 * @author xieyubin
 * @since 2023-04-11 21:47:39
 */
@Data
public class MenuUserQueryRequest {

    @NotBlank(message = "菜单类型不能为空！")
    @Schema(description = "渠道 01web 02 app")
    private String channel;
}
