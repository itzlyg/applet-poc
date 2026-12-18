package cn.sinozg.applet.biz.device.vo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2026-12-18 15:47:13
 */
@Data
public class RecordStatusCache {

    @Schema(description = "批次号")
    private String batchNo;

    @Schema(description = "排序")
    private int index;

    @Schema(description = "计数")
    private int count;

    @Schema(description = "告警类型")
    private String alertType;

    @Schema(description = "第一次上报的时间戳")
    private long firstTime;
}
