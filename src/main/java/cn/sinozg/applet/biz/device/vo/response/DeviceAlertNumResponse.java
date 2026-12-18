package cn.sinozg.applet.biz.device.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 17:43:13
 */
@Data
public class DeviceAlertNumResponse {

    @Schema(description = "总数")
    private long totalNum;

    @Schema(description = "告警数")
    private long alertNum;

    @Schema(description = "预警数")
    private long warningNum;

    @Schema(description = "正常数")
    private long normalNum;
}
