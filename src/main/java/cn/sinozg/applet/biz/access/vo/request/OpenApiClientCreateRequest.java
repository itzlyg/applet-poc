package cn.sinozg.applet.biz.access.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 授权客户端表 新增请求参数
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Data
@Schema(name = "OpenApiClientCreateRequest", description = "授权客户端 新增请求参数")
public class OpenApiClientCreateRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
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
