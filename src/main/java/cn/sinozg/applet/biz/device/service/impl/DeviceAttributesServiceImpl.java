package cn.sinozg.applet.biz.device.service.impl;

import cn.sinozg.applet.biz.device.entity.DeviceAttributes;
import cn.sinozg.applet.biz.device.entity.DeviceInfo;
import cn.sinozg.applet.biz.device.factory.AttributesConfigFactory;
import cn.sinozg.applet.biz.device.mapper.DeviceAttributesMapper;
import cn.sinozg.applet.biz.device.mapper.DeviceInfoMapper;
import cn.sinozg.applet.biz.device.service.DeviceAlertRecordService;
import cn.sinozg.applet.biz.device.service.DeviceAttributesService;
import cn.sinozg.applet.biz.device.vo.model.AlertAttributeConfig;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesCreateRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesPageRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesUpdateRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PageUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 设备属性定义 服务实现类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Slf4j
@Service
public class DeviceAttributesServiceImpl extends ServiceImpl<DeviceAttributesMapper, DeviceAttributes> implements DeviceAttributesService {

    @Resource
    private DeviceAttributesMapper mapper;

    @Resource
    private DeviceInfoMapper deviceInfoMapper;

    @Resource
    private DeviceAlertRecordService deviceAlertRecordService;

    @Override
    public void createInfo(DeviceAttributesCreateRequest params) {
        DeviceAttributes entity = PojoUtil.copyBean(params, DeviceAttributes.class);
        this.save(entity);
    }

    @Override
    public DeviceAttributesInfoResponse getInfoById(String id) {
        DeviceAttributes entity = this.infoById(id);
        return PojoUtil.copyBean(entity, DeviceAttributesInfoResponse.class);
    }

    @Override
    public void deleteInfo(String id) {
        DeviceAttributes dbInfo = this.infoById(id);
        this.removeById(dbInfo.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInfo(DeviceAttributesUpdateRequest params) {
        DeviceAttributes dbInfo = this.infoById(params.getId());
        DeviceAttributes entity = PojoUtil.copyBean(params, DeviceAttributes.class);
        if (!params.isAlertEnable()) {
            DeleteRecordByDisableRequest disable = new DeleteRecordByDisableRequest();
            disable.setAttributeValue(dbInfo.getAttributeValue());
            disable.setDeviceType(dbInfo.getDeviceType());
            deviceAlertRecordService.deleteByDisable(disable);
        }
        this.updateById(entity);
    }

    @Override
    public void refreshDeviceAlertConfig() {
        Map<String, Map<String, AlertAttributeConfig>> configMap = HashMap.newHashMap(16);
        List<AlertAttributeConfig> configs = mapper.attributeConfig();
        Map<String, List<AlertAttributeConfig>> map = PojoUtil.groupMap(configs, AlertAttributeConfig::getDeviceType);
        for (Map.Entry<String, List<AlertAttributeConfig>> e : map.entrySet()) {
            configMap.put(e.getKey(), PojoUtil.toMap(e.getValue(), AlertAttributeConfig::getAttributeValue));
        }
        List<DeviceInfo> deviceList = deviceInfoMapper.deviceIdTypeMapper();
        Map<String, String> idMapper = PojoUtil.toMap(deviceList, DeviceInfo::getId, DeviceInfo::getDeviceType);
        AttributesConfigFactory.refreshData(configMap, idMapper);
    }

    @Override
    public BasePageResponse<List<DeviceAttributesPageResponse>> pageInfo(PagingRequest page, DeviceAttributesPageRequest params) {
        PageUtil<DeviceAttributesPageResponse, DeviceAttributesPageRequest> pu = mapper::pageInfo;
        return pu.page(page, params);
    }

    /**
     * 查询详情
     * @param id 主键id
     * @return 实体对象
     */
    private DeviceAttributes infoById(String id){
        DeviceAttributes entity = this.getById(id);
        if (entity == null) {
            throw new AppException("未找到设备属性定义！");
        }
        return entity;
    }
}
