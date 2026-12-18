package cn.sinozg.applet.biz.device.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 设备属性告警信息表 分页返回参数
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@Schema(name = "DeviceAlertPageResponse", description = "设备属性告警信息 分页返回参数")
public class DeviceAlertPageResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    private String id;

    /** 设备ID */
    @Schema(description = "设备ID")
    private String deviceId;

    /** 属性值 */
    @Schema(description = "属性值")
    private String attributeValue;

    /** 告警类型 */
    @Schema(description = "告警类型")
    private String alarmType;

    /** 当前值 */
    @Schema(description = "当前值")
    private BigDecimal currentValue;

    /** 阈值 */
    @Schema(description = "阈值")
    private BigDecimal thresholdValue;

    /** 告警时间 */
    @Schema(description = "告警时间")
    private LocalDateTime alertTime;
}
