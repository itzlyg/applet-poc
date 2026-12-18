package cn.sinozg.applet.biz.device.vo.model;

import java.math.BigDecimal;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 15:12:13
 */
@Data
public class DeviceAttributeAlertAdd {

    private String attributeValue;

    private BigDecimal curValue;

    public DeviceAttributeAlertAdd(String attributeValue, BigDecimal curValue) {
        this.attributeValue = attributeValue;
        this.curValue = curValue;
    }
}
