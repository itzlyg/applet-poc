package cn.sinozg.applet.biz.access.entity;

import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户授权信息表
 * @author xieyubin
 * @since 2026-11-10 22:44:49
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user_mfa_info")
@Schema(name = "UserMfaInfo", description = "用户授权信息")
public class UserMfaInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 用户ID */
    @Schema(description = "用户ID")
    @TableField("user_id")
    private String userId;

    /** 是否开启mfa */
    @Schema(description = "是否开启mfa")
    @TableField("mfa_enable")
    private String mfaEnable;

    /** 授权密钥 */
    @Schema(description = "授权密钥")
    @TableField("secret_sey")
    private String secretSey;

    /** 租户id */
    @Schema(description = "租户id")
    @TableField(value = "tenant_id", updateStrategy = FieldStrategy.NEVER)
    private String tenantId;
}
