package cn.sinozg.applet.biz.access.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 授权客户端表 详情返回信息
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Data
@Schema(name = "OpenApiClientInfoResponse", description = "授权客户端 详情返回信息")
public class OpenApiClientInfoResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /** 主键id */
    @Schema(description = "主键id")
    private String id;

    /** 绑定的用户 */
    @Schema(description = "绑定的用户")
    private String userId;

    /** 应用ID */
    @Schema(description = "应用ID")
    private String appId;

    /** 应用密钥 */
    @Schema(description = "应用密钥")
    private String appSecret;

    /** 可以访问的地址 */
    @Schema(description = "可以访问的地址")
    private String authUrl;

    /** 过期时间 */
    @Schema(description = "过期时间")
    private LocalDateTime expireTime;
}
