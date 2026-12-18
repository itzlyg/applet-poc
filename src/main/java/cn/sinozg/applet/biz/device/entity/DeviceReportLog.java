package cn.sinozg.applet.biz.device.entity;

import cn.sinozg.applet.biz.device.vo.model.DeviceReportLogExt;
import cn.sinozg.applet.common.annotation.JsonField;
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
 * 设备数据上报流水记录表
 * @author xieyubin
 * @since 2026-12-18 17:36:58
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_dev_device_report_log")
@Schema(name = "DeviceReportLog", description = "设备数据上报流水记录")
public class DeviceReportLog extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 上报设备ID */
    @Schema(description = "上报设备ID")
    @TableField("device_id")
    private String deviceId;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    @TableField("data_num_one")
    private BigDecimal dataNumOne;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    @TableField("data_num_two")
    private BigDecimal dataNumTwo;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    @TableField("data_num_thr")
    private BigDecimal dataNumThr;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    @TableField("data_num_fou")
    private BigDecimal dataNumFou;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    @TableField("data_num_fiv")
    private BigDecimal dataNumFiv;

    /** 上报数据字符串1 */
    @Schema(description = "上报数据字符串1")
    @TableField("data_str_one")
    private String dataStrOne;

    /** 上报数据字符串2 */
    @Schema(description = "上报数据字符串2")
    @TableField("data_str_two")
    private String dataStrTwo;

    /** 其他上报数据 */
    @JsonField
    @Schema(description = "其他上报数据")
    @TableField("report_data")
    private DeviceReportLogExt reportData;

    /** 上报时间 */
    @Schema(description = "上报时间")
    @TableField("report_time")
    private LocalDateTime reportTime;
}
