package cn.sinozg.applet.biz.device.entity;

import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 设备属性告警流水表
 * @author xieyubin
 * @since 2026-12-18 15:24:01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_dev_device_alert_record")
@Schema(name = "DeviceAlertRecord", description = "设备属性告警流水")
public class DeviceAlertRecord extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 设备ID */
    @Schema(description = "设备ID")
    @TableField("device_id")
    private String deviceId;

    /** 属性值 */
    @Schema(description = "属性值")
    @TableField("attribute_value")
    private String attributeValue;

    /** 告警类型 */
    @Schema(description = "告警类型")
    @TableField("alarm_type")
    private String alarmType;

    /** 分组key */
    @Schema(description = "分组key")
    @TableField("group_key")
    private String groupKey;

    /** 当前值 */
    @Schema(description = "当前值")
    @TableField("cur_value")
    private BigDecimal curValue;

    /** 阈值 */
    @Schema(description = "阈值")
    @TableField("threshold_value")
    private BigDecimal thresholdValue;

    /** 批次号 */
    @Schema(description = "批次号")
    @TableField("batch_no")
    private String batchNo;

    /** 是否已经处理 */
    @Schema(description = "是否已经处理")
    @TableField("processed")
    private boolean processed;

    /** 当前组重复的次数 */
    @Schema(description = "当前组重复的次数")
    @TableField("repeat_group_count")
    private Integer repeatGroupCount;

    /** 第一次的时间戳 */
    @Schema(description = "第一次的时间戳")
    @TableField("first_time")
    private Long firstTime;

    /** 当前上报时间戳 */
    @Schema(description = "当前上报时间戳")
    @TableField("cur_time")
    private LocalDateTime curTime;
}
