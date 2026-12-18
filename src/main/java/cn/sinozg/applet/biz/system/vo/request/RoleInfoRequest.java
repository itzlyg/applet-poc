package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * 角色新增修改实体
 * @author xieyubin
 * @since 2023-04-11 20:58:10
 */
@Data
public class RoleInfoRequest {

    @Schema(description = "主键ID")
    private String id;

    @NotBlank(message = "角色名称不能为空！")
    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "备注信息")
    private String roleDesc;
}
