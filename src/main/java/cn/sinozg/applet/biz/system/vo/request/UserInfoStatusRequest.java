package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 用户信息表表 新增请求参数
 * @author xieyubin
 * @since 2023-03-24 14:52:38
 */
@Data
@Schema(name = "UserInfoStatusRequest", description = "用户信息表 状态修改")
public class UserInfoStatusRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    @Schema(description = "用户ID")
    @NotBlank(message = "ID不能为空！")
    private String id;


    /** 帐号状态;00正常 01停用 */
    @NotBlank(message = "状态不能为空！")
    @Schema(description = "帐号状态;01正常 02停用")
    private String dataStatus;
}
