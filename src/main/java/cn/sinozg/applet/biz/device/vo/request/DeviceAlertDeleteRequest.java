package cn.sinozg.applet.biz.device.vo.request;

import java.time.LocalDateTime;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 22:36:13
 */
@Data
public class DeviceAlertDeleteRequest {

    private String deviceId;

    private String attributeValue;

    private LocalDateTime alertTime;

    public DeviceAlertDeleteRequest(String deviceId, String attributeValue) {
        this(deviceId, attributeValue, null);
    }

    public DeviceAlertDeleteRequest(String deviceId, String attributeValue, LocalDateTime alertTime) {
        this.deviceId = deviceId;
        this.attributeValue = attributeValue;
        this.alertTime = alertTime;
    }
}
