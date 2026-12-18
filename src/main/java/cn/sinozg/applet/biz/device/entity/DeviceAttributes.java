package cn.sinozg.applet.biz.device.entity;

import cn.sinozg.applet.common.annotation.OptLogField;
import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 设备属性定义表
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_dev_device_attributes")
@Schema(name = "DeviceAttributes", description = "设备属性定义")
public class DeviceAttributes extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @OptLogField(id = true)
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 设备类型 */
    @OptLogField
    @Schema(description = "设备类型")
    @TableField("device_type")
    private String deviceType;

    /** 字段类型 */
    @OptLogField
    @Schema(description = "字段类型")
    @TableField("data_type")
    private String dataType;

    /** 属性值 */
    @OptLogField
    @Schema(description = "属性值")
    @TableField("attribute_value")
    private String attributeValue;

    /** 属性名称 */
    @OptLogField(desc = "名称")
    @Schema(description = "属性名称")
    @TableField("attribute_name")
    private String attributeName;

    /** 是否开启告警 */
    @OptLogField(desc = "开启告警")
    @Schema(description = "是否开启告警")
    @TableField("alert_enable")
    private boolean alertEnable;

    /** 预警阈值 */
    @OptLogField
    @Schema(description = "预警阈值")
    @TableField("warning_threshold")
    private BigDecimal warningThreshold;

    /** 告警阈值 */
    @OptLogField
    @Schema(description = "告警阈值")
    @TableField("alert_threshold")
    private BigDecimal alertThreshold;

    /** 连续告警窗口时间 秒 */
    @OptLogField
    @Schema(description = "连续告警窗口时间 秒")
    @TableField("window_time")
    private Integer windowTime;

    /** 连续告警次数 */
    @OptLogField
    @Schema(description = "连续告警次数")
    @TableField("consecutive_count")
    private Integer consecutiveCount;

    /** 恢复正常连续的次数 */
    @OptLogField
    @Schema(description = "恢复正常连续的次数")
    @TableField("recovery_count")
    private Integer recoveryCount;
}
