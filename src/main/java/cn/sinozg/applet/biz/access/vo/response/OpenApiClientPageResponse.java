package cn.sinozg.applet.biz.access.vo.response;

import cn.sinozg.applet.common.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 授权客户端表 分页返回参数
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Data
@Schema(name = "OpenApiClientPageResponse", description = "授权客户端 分页返回参数")
public class OpenApiClientPageResponse implements Serializable {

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

    /** 创建时间 */
    @Schema(description = "创建时间")
    @JsonFormat(pattern = DateUtil.YYYY_MM_DD_HH_MM_SS)
    private LocalDateTime createdTime;
}
