package cn.sinozg.applet.biz.explore.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * 导出实例
 * @author xieyubin
 * @since 2023-04-30 21:10:20
 */
@Getter
@Setter
public class ExcelImportResponse {
    @Schema(description = "编号")
    private String id;
    @Schema(description = "姓名")
    private String name;
    @Schema(description = "数据转义")
    private String dict;
    @Schema(description = "枚举值")
    private String enums;
    @Schema(description = "时间")
    private LocalDateTime ldt;
    @Schema(description = "图片地址")
    private String pic;
    private String nonce;
    private Double bd;
}
