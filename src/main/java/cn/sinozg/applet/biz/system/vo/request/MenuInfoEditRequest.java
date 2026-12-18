package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * 
 * @author xieyubin
 * @since 2022-11-20 20:37:50
 */
@Data
public class MenuInfoEditRequest {

    /** 菜单ID */
    @Schema(description = "菜单ID")
    @NotBlank(message = "ID不能为空！")
    private String id;

    @NotBlank(message = "菜单名称不能为空！")
    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "菜单路由URL")
    private String menuUrl;

    @Schema(description = "图标类型;01:el 02:svg")
    private String iconType;

    @Schema(description = "菜单图标")
    private String menuIcon;

    @Schema(description = "备注")
    private String remark;
}