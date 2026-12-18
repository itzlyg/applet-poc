package cn.sinozg.applet.biz.explore.vo.model;

import cn.sinozg.applet.common.annotation.DictTrans;
import cn.sinozg.applet.common.annotation.PicUrl;
import cn.sinozg.applet.common.enums.DictType;
import cn.sinozg.applet.common.excel.ExcelWriteConverter;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.apache.fesod.sheet.annotation.ExcelProperty;
import org.apache.fesod.sheet.annotation.format.NumberFormat;

/**
* 导出实例
 * @author xieyubin
 * @since 2023-04-30 21:07:16
 */
@Getter
@Setter
public class ExcelExport {

    @ExcelProperty("编号")
    private String id;
    @ExcelProperty("姓名")
    private String name;
    @DictTrans(type = DictType.GENDER)
    @ExcelProperty(value = "数据转义", converter = ExcelWriteConverter.class)
    private String dict;
    @DictTrans(pairs = {"01:男", "02:女" })
    @ExcelProperty(value = "枚举值", converter = ExcelWriteConverter.class)
    private String enums;
    @ExcelProperty("时间")
    private LocalDateTime ldt;
    @PicUrl
    @ExcelProperty(value = "图片地址", converter = ExcelWriteConverter.class)
    private String pic;
    @NumberFormat("#,##0")
    @ExcelProperty("小数")
    private Double bd;
}
