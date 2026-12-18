package cn.sinozg.applet.biz.device.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 17:45:13
 */
@Data
public class DeviceAlertNumRequest {

    @Schema(description = "设备类型")
    private String deviceType;
}
