package cn.sinozg.applet.biz.access.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 授权客户端表 修改请求参数
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Data
@Schema(name = "OpenApiClientUpdateRequest", description = "授权客户端 修改请求参数")
public class OpenApiClientUpdateRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /** 主键id */
    @Schema(description = "主键id")
    @NotBlank(message = "id不能为空")
    private String id;

    /** 绑定的用户 */
    @Schema(description = "绑定的用户")
    private String userId;

    /** 可以访问的地址 */
    @Schema(description = "可以访问的地址")
    private String authUrl;

    /** 过期时间 */
    @Schema(description = "过期时间")
    private LocalDateTime expireTime;
}
