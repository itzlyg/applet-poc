package cn.sinozg.applet.biz.device.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 设备数据上报流水记录表 分页返回参数
 * @author xieyubin
 * @since 2026-12-18 17:36:58
 */
@Data
@Schema(name = "DeviceReportLogPageResponse", description = "设备数据上报流水记录 分页返回参数")
public class DeviceReportLogPageResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    private String id;

    /** 上报设备ID */
    @Schema(description = "上报设备ID")
    private String deviceId;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    private BigDecimal dataNumOne;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    private BigDecimal dataNumTwo;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    private BigDecimal dataNumThr;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    private BigDecimal dataNumFou;

    /** 上报数据1 */
    @Schema(description = "上报数据1")
    private BigDecimal dataNumFiv;

    /** 上报数据字符串1 */
    @Schema(description = "上报数据字符串1")
    private String dataStrOne;

    /** 上报数据字符串2 */
    @Schema(description = "上报数据字符串2")
    private String dataStrTwo;

    /** 上报时间 */
    @Schema(description = "上报时间")
    private LocalDateTime reportTime;
}
