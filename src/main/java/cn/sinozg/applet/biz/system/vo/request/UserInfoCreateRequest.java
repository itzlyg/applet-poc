package cn.sinozg.applet.biz.system.vo.request;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

/**
 * 用户信息表表 新增请求参数
 * @author xieyubin
 * @since 2023-03-24 14:52:38
 */
@Data
@Schema(name = "UserInfoCreateRequest", description = "用户信息表 新增请求参数")
public class UserInfoCreateRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 用户账号 */
    @Schema(description = "用户账号")
    @NotBlank(message = "账号不能为空！")
    private String userName;

    /** 用户昵称 */
    @Schema(description = "用户昵称")
    @NotBlank(message = "用户昵称不能为空！")
    private String nickName;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    private String email;

    /** 手机号码 */
    @Schema(description = "手机号码")
    private String phoneNum;

    /** 密码 */
    @Schema(description = "密码")
    private String password;

    /** 用户性别 */
    @Schema(description = "用户性别")
    private String sex;

    /** 帐号状态 */
    @Schema(description = "帐号状态")
    private String dataStatus;

    @Schema(description = "角色集合")
    @NotNull(message = "角色集合不能为空！")
    private List<String> roleIds;

    @TableField(value = "remark")
    private String remark;
}
