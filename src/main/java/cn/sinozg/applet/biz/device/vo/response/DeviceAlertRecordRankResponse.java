package cn.sinozg.applet.biz.device.vo.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 15:16:13
 */
@Data
public class DeviceAlertRecordRankResponse {

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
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

    /** 分组key */
    @Schema(description = "分组key")
    private String groupKey;

    /** 当前值 */
    @Schema(description = "当前值")
    private BigDecimal curValue;

    /** 阈值 */
    @Schema(description = "阈值")
    private BigDecimal thresholdValue;

    /** 当前组重复的次数 */
    @Schema(description = "当前组重复的次数")
    private Integer repeatGroupCount;

    /** 当前上报时间戳 */
    @Schema(description = "当前上报时间戳")
    private LocalDateTime curTime;

    @Schema(description = "是否已经处理")
    private boolean processed;

    @Schema(description = "第一次上报的时间戳")
    private long firstTime;
}
