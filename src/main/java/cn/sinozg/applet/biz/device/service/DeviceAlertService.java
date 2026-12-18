package cn.sinozg.applet.biz.device.service;

import cn.sinozg.applet.biz.device.entity.DeviceAlert;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertDeleteRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertNumRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertNumResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.util.List;

/**
 * 设备属性告警信息 服务类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
public interface DeviceAlertService extends IService<DeviceAlert> {

    /**
     * 查询详情
     * @param id 主键
     * @return 对象
     */
    DeviceAlertInfoResponse getInfoById(String id);

    void deleteAlertBatch(List<DeviceAlertDeleteRequest> alerts);

    void deleteByDeviceType(DeleteRecordByDisableRequest params);

    DeviceAlertNumResponse alertNum(DeviceAlertNumRequest params);
    /**
     * 分页查询
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    BasePageResponse<List<DeviceAlertPageResponse>> pageInfo(PagingRequest page, DeviceAlertPageRequest params);
}
