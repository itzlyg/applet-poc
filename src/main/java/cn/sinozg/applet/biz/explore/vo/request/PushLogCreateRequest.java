package cn.sinozg.applet.biz.explore.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 推送日志表 新增请求参数
 * @author xieyubin
 * @since 2026-12-18 16:47:11
 */
@Data
@Schema(name = "PushLogCreateRequest", description = "推送日志 新增请求参数")
public class PushLogCreateRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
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

}
