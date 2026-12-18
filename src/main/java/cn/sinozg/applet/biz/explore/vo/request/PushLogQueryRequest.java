package cn.sinozg.applet.biz.explore.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 推送日志表 分页请求参数
 * @author xieyubin
 * @since 2026-12-18 16:07:26
 */
@Data
@Schema(name = "PushLogQueryRequest", description = "推送日志 分页请求参数")
public class PushLogQueryRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "查询时间不能为空！")
    @Schema(description = "查询时间 yyyy-MM-dd")
    private String dateTime;
}
