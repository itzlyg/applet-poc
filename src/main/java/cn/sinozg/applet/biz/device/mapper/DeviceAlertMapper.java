package cn.sinozg.applet.biz.device.mapper;

import cn.sinozg.applet.biz.device.entity.DeviceAlert;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertDeleteRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertNumRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertNumResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertPageResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 设备属性告警信息 Mapper 接口
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
public interface DeviceAlertMapper extends BaseMapper<DeviceAlert> {

    long deleteAlertBatch(@Param("list") List<DeviceAlertDeleteRequest> alerts);

    void deleteByDeviceType(@Param("p") DeleteRecordByDisableRequest params);

    DeviceAlertNumResponse alertNum(@Param("p") DeviceAlertNumRequest params);

    /**
     * 根据条件分页查询设备属性告警信息列表
     *
     * @param page 分页信息
     * @param params 设备属性告警信息信息
     * @return 设备属性告警信息信息集合信息
     */
    IPage<DeviceAlertPageResponse> pageInfo(Page<DeviceAlertPageResponse> page, @Param("p") DeviceAlertPageRequest params);
}
