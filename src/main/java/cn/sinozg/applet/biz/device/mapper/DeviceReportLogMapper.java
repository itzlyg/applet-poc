package cn.sinozg.applet.biz.device.mapper;

import cn.sinozg.applet.biz.device.entity.DeviceReportLog;
import cn.sinozg.applet.biz.device.vo.request.DeviceReportLogExportRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceReportLogPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceReportLogExportResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceReportLogPageResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 设备数据上报流水记录 Mapper 接口
 * @author xieyubin
 * @since 2026-12-18 17:36:58
 */
public interface DeviceReportLogMapper extends BaseMapper<DeviceReportLog> {

    List<DeviceReportLogExportResponse> allListData (@Param("p") DeviceReportLogExportRequest params);

    /**
     * 根据条件分页查询设备数据上报流水记录列表
     *
     * @param page 分页信息
     * @param params 设备数据上报流水记录信息
     * @return 设备数据上报流水记录信息集合信息
     */
    IPage<DeviceReportLogPageResponse> pageInfo(Page<DeviceReportLogPageResponse> page, @Param("p") DeviceReportLogPageRequest params);
}
