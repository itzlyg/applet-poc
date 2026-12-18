package cn.sinozg.applet.biz.explore.service.impl;

import cn.sinozg.applet.biz.explore.service.ExcelService;
import cn.sinozg.applet.biz.explore.vo.model.ExcelImport;
import cn.sinozg.applet.biz.explore.vo.model.ExcelOtherExport;
import cn.sinozg.applet.biz.explore.vo.response.ExcelImportResponse;
import cn.sinozg.applet.common.core.model.ImportExcelResult;
import cn.sinozg.applet.common.function.FunctionException;
import cn.sinozg.applet.common.utils.BizUtil;
import cn.sinozg.applet.common.utils.ExcelUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import cn.sinozg.applet.common.utils.SnowFlake;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author xieyubin
 * @since 2026-06-09 18:43:11
 */
@Slf4j
@Service
public class ExampleServiceImpl implements ExcelService {

    private static final String TEMPLATE_PATH = "templates/air_port.xlsx";

    @Override
    public List<ExcelImportResponse> importExcel(MultipartFile file) {
        FunctionException<ExcelImport, ExcelImportResponse> function = vo -> {
            ExcelImportResponse dto = PojoUtil.copyBean(vo, ExcelImportResponse.class);
            dto.setNonce(SnowFlake.genId());
            return dto;
        };
        ImportExcelResult<ExcelImportResponse> result = ExcelUtil.importExcel(file, function , ExcelImport.class);
        return result.getData();
    }

    @Override
    public void exportExcel(HttpServletResponse response) {
        List<ExcelImport> list = exportData();
        ExcelUtil.exportSingleFile(response, null, list, null);
    }

    @Override
    public void exportWithTemp(HttpServletResponse response) {
        List<ExcelImport> list = exportData();
        ExcelOtherExport other = new ExcelOtherExport();
        other.setBeginDate(ldt(true));
        other.setEndDate(ldt(false));
        ExcelUtil.exportWithTemp(response, TEMPLATE_PATH, list, other);
    }

    @Override
    public void downloadTemp(HttpServletResponse response) {
        ExcelUtil.downloadExcelTemp(response, TEMPLATE_PATH);
    }

    private LocalDateTime ldt (boolean min){
        LocalDateTime ldt = Year.now().atDay(1).atStartOfDay();
        if (!min) {
            ldt = ldt.plusYears(1).minusNanos(1);
        }
        return ldt;
    }

    private List<ExcelImport> exportData(){
        List<ExcelImport> list = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            ExcelImport user = new ExcelImport();
            user.setId(SnowFlake.genId());
            // 安全模式
            user.setName(RandomStringUtils.secure().nextAlphanumeric(BizUtil.endInt(64)));
            user.setEnums(BizUtil.nextCode( 3));
            user.setDict(BizUtil.nextCode(3));
            user.setPic(SnowFlake.genId());
            user.setBd((double) Math.round(BizUtil.nextDouble(1, 1000) * 10000) /10000);
            user.setLdt(LocalDateTime.now().minusMinutes(BizUtil.nextInt(10000000)));
            list.add(user);
        }
        return list;
    }
}
