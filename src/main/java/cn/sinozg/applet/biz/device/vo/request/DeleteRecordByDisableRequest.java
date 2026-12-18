package cn.sinozg.applet.biz.device.vo.request;

import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 10:36:13
 */
@Data
public class DeleteRecordByDisableRequest {

    private String deviceType;
    private String attributeValue;
}
