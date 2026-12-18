package cn.sinozg.applet.biz.device.service;

import cn.sinozg.applet.biz.device.entity.DeviceAttributes;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesCreateRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesPageRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesUpdateRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.util.List;

/**
 * 设备属性定义 服务类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
public interface DeviceAttributesService extends IService<DeviceAttributes> {
    /**
     * 新增设备属性定义
     * @param params 设备属性定义
     */
    void createInfo (DeviceAttributesCreateRequest params);

    /**
     * 查询详情
     * @param id 主键
     * @return 对象
     */
    DeviceAttributesInfoResponse getInfoById(String id);
    /**
     * 根据主键删除数据
     * @param id 主键
     */
    void deleteInfo(String id);
    /**
    * 修改设备属性定义
    * @param params 设备属性定义
    */
    void updateInfo(DeviceAttributesUpdateRequest params);

    void refreshDeviceAlertConfig();
    /**
     * 分页查询
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    BasePageResponse<List<DeviceAttributesPageResponse>> pageInfo(PagingRequest page, DeviceAttributesPageRequest params);
}
