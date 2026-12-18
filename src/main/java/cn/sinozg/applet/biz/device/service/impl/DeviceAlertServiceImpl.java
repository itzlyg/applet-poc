package cn.sinozg.applet.biz.device.service.impl;

import cn.sinozg.applet.biz.device.entity.DeviceAlert;
import cn.sinozg.applet.biz.device.mapper.DeviceAlertMapper;
import cn.sinozg.applet.biz.device.service.DeviceAlertService;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertDeleteRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertNumRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertNumResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PageUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 设备属性告警信息 服务实现类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Service
public class DeviceAlertServiceImpl extends ServiceImpl<DeviceAlertMapper, DeviceAlert> implements DeviceAlertService {

    @Resource
    private DeviceAlertMapper mapper;

    @Override
    public DeviceAlertInfoResponse getInfoById(String id) {
        DeviceAlert entity = this.infoById(id);
        return PojoUtil.copyBean(entity, DeviceAlertInfoResponse.class);
    }

    @Override
    public void deleteAlertBatch(List<DeviceAlertDeleteRequest> alerts) {
        mapper.deleteAlertBatch(alerts);
    }

    @Override
    public void deleteByDeviceType(DeleteRecordByDisableRequest params) {
        mapper.deleteByDeviceType(params);
    }


    @Override
    public DeviceAlertNumResponse alertNum(DeviceAlertNumRequest params) {
        return mapper.alertNum(params);
    }

    @Override
    public BasePageResponse<List<DeviceAlertPageResponse>> pageInfo(PagingRequest page, DeviceAlertPageRequest params) {
        PageUtil<DeviceAlertPageResponse, DeviceAlertPageRequest> pu = mapper::pageInfo;
        return pu.page(page, params);
    }

    /**
     * 查询详情
     * @param id 主键id
     * @return 实体对象
     */
    private DeviceAlert infoById(String id){
        DeviceAlert entity = this.getById(id);
        if (entity == null) {
            throw new AppException("未找到设备属性告警信息！");
        }
        return entity;
    }
}
