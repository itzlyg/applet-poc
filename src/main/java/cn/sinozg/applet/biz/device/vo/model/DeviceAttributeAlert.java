package cn.sinozg.applet.biz.device.vo.model;

import cn.sinozg.applet.biz.device.enums.AlarmType;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertRecordRankResponse;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 15:43:13
 */
@Data
public class DeviceAttributeAlert {

    private AlarmType type;

    private String rankId;

    private String deviceId;

    private String attributeValue;

    private BigDecimal curValue;

    private BigDecimal thresholdValue;

    private LocalDateTime curTime;


    public DeviceAttributeAlert(AlarmType type, DeviceAlertRecordRankResponse rank){
        this.type = type;
        this.rankId = rank.getId();
        this.deviceId = rank.getDeviceId();
        this.attributeValue = rank.getAttributeValue();
        this.curValue = rank.getCurValue();
        this.thresholdValue = rank.getThresholdValue();
        this.curTime = rank.getCurTime();
    }
}
