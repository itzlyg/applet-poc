package cn.sinozg.applet.biz.explore.vo.response;

import cn.sinozg.applet.common.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 推送日志表 分页返回参数
 * @author xieyubin
 * @since 2026-12-18 16:07:26
 */
@Data
@Schema(name = "PushLogListResponse", description = "推送日志 分页返回参数")
public class PushLogListResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /** 主键 */
    @Schema(description = "主键")
    private String id;

    /** 推送ID */
    @Schema(description = "推送ID")
    private String pushId;

    /** 推送类型 */
    @Schema(description = "推送类型")
    private String pushType;

    /** 摘要 */
    @Schema(description = "摘要")
    private String summary;

    /** 文本信息 */
    @Schema(description = "文本信息")
    private String content;

    /** 状态 */
    @Schema(description = "状态")
    private Integer status;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @JsonFormat(pattern = DateUtil.YYYY_MM_DD_HH_MM_SS)
    private LocalDateTime createdTime;
}
