package cn.sinozg.applet.biz.device.service;

import cn.sinozg.applet.biz.device.entity.DeviceInfo;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoCreateRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoPageRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoUpdateRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceInfoInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceInfoPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.util.List;

/**
 * 设备信息表 服务类
 * @author xieyubin
 * @since 2026-12-18 14:02:30
 */
public interface DeviceInfoService extends IService<DeviceInfo> {
    /**
     * 新增设备信息表
     * @param params 设备信息表
     */
    void createInfo (DeviceInfoCreateRequest params);

    /**
     * 查询详情
     * @param id 主键
     * @return 对象
     */
    DeviceInfoInfoResponse getInfoById(String id);
    /**
     * 根据主键删除数据
     * @param id 主键
     */
    void deleteInfo(String id);
    /**
    * 修改设备信息表
    * @param params 设备信息表
    */
    void updateInfo(DeviceInfoUpdateRequest params);

    /**
     * 分页查询
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    BasePageResponse<List<DeviceInfoPageResponse>> pageInfo(PagingRequest page, DeviceInfoPageRequest params);
}
