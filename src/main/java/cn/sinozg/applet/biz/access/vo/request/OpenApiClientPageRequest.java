package cn.sinozg.applet.biz.access.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 授权客户端表 分页请求参数
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Data
@Schema(name = "OpenApiClientPageRequest", description = "授权客户端 分页请求参数")
public class OpenApiClientPageRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "开始时间 yyyy-MM-dd")
    private String beginTime;

    @Schema(description = "结束时间 yyyy-MM-dd")
    private String endTime;
}
