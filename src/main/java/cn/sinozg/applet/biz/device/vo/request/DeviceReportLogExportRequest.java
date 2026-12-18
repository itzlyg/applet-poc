package cn.sinozg.applet.biz.device.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 设备数据上报流水导出
 * @author xieyubin
 * @since 2026-12-18 17:36:58
 */
@Data
public class DeviceReportLogExportRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "设备ID不能为空！")
    @Schema(description = "设备ID")
    private String deviceId;

    @NotBlank(message = "查询时间不能为空！")
    @Schema(description = "查询时间 yyyy-MM-dd")
    private String queryTime;
}
