package cn.sinozg.applet.biz.device.vo.model;

import java.time.LocalDateTime;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 15:43:13
 */
@Data
public class AlertDeleteInfo {

    private String deviceId;

    private String attributeValue;

    private LocalDateTime endTime;

    /**
     * 某个设备不再计算 告警，全部删除
     * @param deviceId
     */
    public AlertDeleteInfo(String deviceId) {
        this(deviceId, null, null);
    }

    /**
     * 某个设备的属性不再计算 告警，全部删除
     * @param deviceId 设备id
     * @param attributeValue 属性
     */
    public AlertDeleteInfo(String deviceId, String attributeValue) {
        this(deviceId, attributeValue, null);
    }

    /**
     * 删除属性之前的数据
     * @param deviceId
     * @param attributeValue
     * @param endTime
     */
    public AlertDeleteInfo(String deviceId, String attributeValue, LocalDateTime endTime) {
        this.deviceId = deviceId;
        this.attributeValue = attributeValue;
        this.endTime = endTime;
    }
}
