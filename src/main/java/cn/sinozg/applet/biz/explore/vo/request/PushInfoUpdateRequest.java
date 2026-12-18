package cn.sinozg.applet.biz.explore.vo.request;

import cn.sinozg.applet.biz.explore.vo.model.PushInfoData;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 推送信息表 修改请求参数
 * @author xieyubin
 * @since 2026-12-18 17:17:59
 */
@Data
@Schema(name = "PushInfoUpdateRequest", description = "推送信息 修改请求参数")
public class PushInfoUpdateRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /** 主键id */
    @Schema(description = "主键id")
    @NotBlank(message = "id不能为空")
    private String id;

    /** 推送类型 */
    @Schema(description = "推送类型")
    private String pushType;

    /** 推送具体信息 */
    @Schema(description = "推送具体信息")
    private PushInfoData pushData;

    /** 总数 */
    @Schema(description = "总数")
    private Integer totalNum;

    /** 平均价格 */
    @Schema(description = "平均价格")
    private BigDecimal avgPrice;

}
