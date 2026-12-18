package cn.sinozg.applet.biz.system.vo.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 菜单树查询
 * @author xieyubin
 * @since 2023-04-11 22:37:24
 */
@Data
public class MenuTreeRequest {

    @Schema(description = "菜单编号")
    private String menuCode;

    @NotBlank(message = "菜单类型不能为空！")
    @Schema(description = "渠道")
    private String channel;

    @JsonIgnore
    private List<String> roleCodes;
}
