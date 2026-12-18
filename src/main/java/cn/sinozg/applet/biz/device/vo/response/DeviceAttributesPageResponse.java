package cn.sinozg.applet.biz.device.vo.response;

import cn.sinozg.applet.common.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 设备属性定义表 分页返回参数
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@Schema(name = "DeviceAttributesPageResponse", description = "设备属性定义 分页返回参数")
public class DeviceAttributesPageResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    private String id;

    /** 设备类型 */
    @Schema(description = "设备类型")
    private String deviceType;

    /** 字段类型 */
    @Schema(description = "字段类型")
    private String dataType;

    /** 属性值 */
    @Schema(description = "属性值")
    private String attributeValue;

    /** 属性名称 */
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

    /** 创建时间 */
    @Schema(description = "创建时间")
    @JsonFormat(pattern = DateUtil.YYYY_MM_DD_HH_MM_SS)
    private LocalDateTime createdTime;
}
