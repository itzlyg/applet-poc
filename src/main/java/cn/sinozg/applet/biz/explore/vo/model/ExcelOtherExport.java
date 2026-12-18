package cn.sinozg.applet.biz.explore.vo.model;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 导出实例
 * @author xieyubin
 * @since 2023-04-30 21:06:51
 */
@Getter
@Setter
public class ExcelOtherExport {

    @ExcelProperty("开始时间")
    private LocalDateTime beginDate;
    @ExcelProperty("结束时间")
    private LocalDateTime endDate;
}
