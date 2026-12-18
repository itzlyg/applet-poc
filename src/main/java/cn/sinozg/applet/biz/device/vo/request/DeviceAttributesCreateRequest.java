package cn.sinozg.applet.biz.device.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 设备属性定义表 新增请求参数
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@Schema(name = "DeviceAttributesCreateRequest", description = "设备属性定义 新增请求参数")
public class DeviceAttributesCreateRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 设备类型 */
    @NotBlank(message = "设备类型不能为空")
    @Schema(description = "设备类型")
    private String deviceType;

    /** 字段类型 */
    @NotBlank(message = "字段类型不能为空")
    @Schema(description = "字段类型")
    private String dataType;

    /** 属性值 */
    @Schema(description = "属性值")
    private String attributeValue;

    /** 属性名称 */
    @NotBlank(message = "属性名称不能为空！")
    @Schema(description = "属性名称")
    private String attributeName;

    /** 是否开启告警 */
    @Schema(description = "是否开启告警")
    private boolean alertEnable;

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
