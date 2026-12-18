package cn.sinozg.applet.biz.device.vo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 15:43:13
 */
@Data
public class AlertAttributeConfig {

    @Schema(description = "设备类型")
    private String deviceType;

    @Schema(description = "属性类型")
    private String attributeValue;

    /** 预警阈值 */
    @Schema(description = "预警阈值")
    private BigDecimal warningThreshold;

    /** 告警阈值 */
    @Schema(description = "告警阈值")
    private BigDecimal alertThreshold;

    /** 连续告警窗口时间 秒 */
    @Schema(description = "连续告警窗口时间 秒")
    private Integer windowTime;

    /** 连续告警次数 */
    @Schema(description = "连续告警次数")
    private Integer consecutiveCount;

    /** 恢复正常连续的次数 */
    @Schema(description = "恢复正常连续的次数")
    private Integer recoveryCount;
}
