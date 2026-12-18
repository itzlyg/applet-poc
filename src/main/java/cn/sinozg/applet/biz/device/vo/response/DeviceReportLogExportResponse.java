package cn.sinozg.applet.biz.device.vo.response;

import java.time.LocalDateTime;
import lombok.Data;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * @author xieyubin
 * @since 2026-12-18 20:43:13
 */
@Data
public class DeviceReportLogExportResponse {

    @ExcelProperty("上报时间")
    private LocalDateTime reportTime;
}
