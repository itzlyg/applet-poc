package cn.sinozg.applet.biz.device.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 设备属性告警信息表 分页请求参数
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@Schema(name = "DeviceAlertPageRequest", description = "设备属性告警信息 分页请求参数")
public class DeviceAlertPageRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "设备ID")
    private String deviceId;

    @Schema(description = "警告类型")
    private String alertType;

    @Schema(description = "开始时间 yyyy-MM-dd")
    private String beginTime;

    @Schema(description = "结束时间 yyyy-MM-dd")
    private String endTime;
}
