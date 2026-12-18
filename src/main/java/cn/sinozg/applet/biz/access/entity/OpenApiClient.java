package cn.sinozg.applet.biz.access.entity;

import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 授权客户端表
 * @author xieyubin
 * @since 2026-10-30 13:26:42
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_auth_open_api_client")
@Schema(name = "OpenApiClient", description = "授权客户端")
public class OpenApiClient extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 绑定的用户 */
    @Schema(description = "绑定的用户")
    @TableField("user_id")
    private String userId;

    /** 应用ID */
    @Schema(description = "应用ID")
    @TableField("app_id")
    private String appId;

    /** 应用密钥 */
    @Schema(description = "应用密钥")
    @TableField("app_secret")
    private String appSecret;

    /** 可以访问的地址 */
    @Schema(description = "可以访问的地址")
    @TableField("auth_url")
    private String authUrl;

    /** 过期时间 */
    @Schema(description = "过期时间")
    @TableField("expire_time")
    private LocalDateTime expireTime;

    /** token */
    @Schema(description = "token")
    @TableField("access_token")
    private String accessToken;

    /** Refresh Token */
    @Schema(description = "Refresh Token")
    @TableField("refresh_token")
    private String refreshToken;

    /** Token 过期时间 */
    @Schema(description = "Token 过期时间")
    @TableField("expires_in")
    private LocalDateTime expiresIn;

    /** Refresh Token 过期时间 */
    @Schema(description = "Refresh Token 过期时间")
    @TableField("refresh_expires_in")
    private LocalDateTime refreshExpiresIn;

    /** 租户id */
    @Schema(description = "租户id")
    @TableField(value = "tenant_id", updateStrategy = FieldStrategy.NEVER)
    private String tenantId;
}
