package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.explore.service.ExcelService;
import cn.sinozg.applet.biz.explore.vo.response.ExcelImportResponse;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.utils.MsgUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * excel 例子
 * @author xieyubin
 * @since 2026-12-18 22:29:20
 */
@Slf4j
@RestController
@RequestMapping("/api/anon/excel")
@Tag(name = "excel-controller", description = "excel")
public class ExcelController {

    @Resource
    private ExcelService excelService;

    /**
     * 导入Excel
     * @param multipartFile 文件
     * @return 结果
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入excel")
    public BaseResponse<List<ExcelImportResponse>> importExcel(@RequestParam("file") MultipartFile multipartFile) {
        List<ExcelImportResponse> list = excelService.importExcel(multipartFile);
        return MsgUtil.ok(list);
    }

    /**
     * 导出excel
     * @param response HttpServletResponse
     */
    @PostMapping("/export")
    @Operation(summary = "导出excel")
    public void exportExcel(HttpServletResponse response) {
        excelService.exportExcel(response);
    }

    @PostMapping("/exportWithTemp")
    @Operation(summary = "导出excel 模板的方式")
    public void exportWithTemp(HttpServletResponse response) {
        excelService.exportWithTemp(response);
    }

    @PostMapping("/downloadTemp")
    @Operation(summary = "下载excel模板")
    public void downloadTemp(HttpServletResponse response) {
        excelService.downloadTemp(response);
    }
}
