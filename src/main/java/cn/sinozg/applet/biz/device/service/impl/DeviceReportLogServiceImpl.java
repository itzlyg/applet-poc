package cn.sinozg.applet.biz.device.service.impl;

import cn.sinozg.applet.biz.device.entity.DeviceInfo;
import cn.sinozg.applet.biz.device.entity.DeviceReportLog;
import cn.sinozg.applet.biz.device.mapper.DeviceInfoMapper;
import cn.sinozg.applet.biz.device.mapper.DeviceReportLogMapper;
import cn.sinozg.applet.biz.device.service.DeviceReportLogService;
import cn.sinozg.applet.biz.device.vo.request.DeviceReportLogExportRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceReportLogPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceReportLogExportResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceReportLogPageResponse;
import cn.sinozg.applet.biz.monthly.handler.MonthlyTableHandler;
import cn.sinozg.applet.biz.monthly.util.MonthlyTableUtil;
import cn.sinozg.applet.common.annotation.MonthlyTable;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.DateUtil;
import cn.sinozg.applet.common.utils.ExcelUtil;
import cn.sinozg.applet.common.utils.PageUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

/**
 * 设备数据上报流水记录 服务实现类
 * @author xieyubin
 * @since 2026-12-18 17:36:58
 */
@Service
public class DeviceReportLogServiceImpl extends ServiceImpl<DeviceReportLogMapper, DeviceReportLog> implements DeviceReportLogService {

    @Resource
    private DeviceReportLogMapper mapper;

    @Resource
    private DeviceInfoMapper deviceInfoMapper;

    /**
     * 自动切换
     * @param deviceReportLog 日志
     */
    @Override
    @MonthlyTable
    public void addReportLog(DeviceReportLog deviceReportLog) {
        this.save(deviceReportLog);
    }

    /**
     * 分页查询 通过spEL 设置 月度
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    @Override
    @MonthlyTable(date = "#params.queryTime")
    public BasePageResponse<List<DeviceReportLogPageResponse>> pageInfo(PagingRequest page, DeviceReportLogPageRequest params) {
        int offset = offsetMonth(params.getQueryTime());
        if (offset < 0) {
            MonthlyTableHandler.select(offset);
        }
        PageUtil<DeviceReportLogPageResponse, DeviceReportLogPageRequest> pu = mapper::pageInfo;
        return pu.page(page, params);
    }

    /**
     * 导出。 在代码里面实现切换
     * @param response
     * @param params
     */
    @Override
    @MonthlyTable(date = "#params.queryTime")
    public void exportReport(HttpServletResponse response, DeviceReportLogExportRequest params) {
        DeviceInfo di = deviceInfoMapper.selectById(params.getDeviceId());
        if (di == null) {
            throw new AppException("设备不存在！");
        }
        int offset = offsetMonth(params.getQueryTime());
        if (offset < 0) {
            MonthlyTableHandler.select(offset);
        }
        List<DeviceReportLogExportResponse> list = mapper.allListData(params);
        if (CollectionUtils.isEmpty(list)) {
            throw new AppException("暂无数据导出！");
        }
        ExcelUtil.exportSingleFile(response, di.getDeviceName() + ".xlsx", list, null);
    }

    private int offsetMonth(String ymd) {
        LocalDate ld = DateUtil.parseDate(ymd);
        return MonthlyTableUtil.offsetMonth(YearMonth.of(ld.getYear(), ld.getMonth()));
    }
}
