package cn.sinozg.applet.biz.explore.vo.model;

import cn.sinozg.applet.common.annotation.DictTrans;
import cn.sinozg.applet.common.enums.DictType;
import cn.sinozg.applet.common.excel.ExcelWriteConverter;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 导出实例,支持国际化
 * @author xieyubin
 * @since 2023-04-30 21:06:32
 */
@Getter
@Setter
public class ExcelImport {
    @ExcelProperty("编号")
    private String id;
    @ExcelProperty("姓名")
    private String name;

    @DictTrans(type = DictType.GENDER)
    @ExcelProperty(value = "数据转义", converter = ExcelWriteConverter.class)
    private String dict;
    @ExcelProperty(value = "枚举值")
    private String enums;
    @ExcelProperty("时间")
    private LocalDateTime ldt;
    @ExcelProperty(value = "图片地址")
    private String pic;
    private Double bd;
}
