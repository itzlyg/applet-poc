package cn.sinozg.applet.biz.device.service;

import cn.sinozg.applet.biz.device.entity.DeviceReportLog;
import cn.sinozg.applet.biz.device.vo.request.DeviceReportLogExportRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceReportLogPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceReportLogPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 设备数据上报流水记录 服务类
 * @author xieyubin
 * @since 2026-12-18 17:36:58
 */
public interface DeviceReportLogService extends IService<DeviceReportLog> {

    void addReportLog(DeviceReportLog deviceReportLog);

    void exportReport(HttpServletResponse response, DeviceReportLogExportRequest params);

    /**
     * 分页查询
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    BasePageResponse<List<DeviceReportLogPageResponse>> pageInfo(PagingRequest page, DeviceReportLogPageRequest params);
}
