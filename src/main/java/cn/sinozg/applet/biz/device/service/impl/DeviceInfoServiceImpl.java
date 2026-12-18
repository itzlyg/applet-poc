package cn.sinozg.applet.biz.device.service.impl;

import cn.sinozg.applet.biz.device.entity.DeviceExt;
import cn.sinozg.applet.biz.device.entity.DeviceInfo;
import cn.sinozg.applet.biz.device.mapper.DeviceInfoMapper;
import cn.sinozg.applet.biz.device.service.DeviceExtService;
import cn.sinozg.applet.biz.device.service.DeviceInfoService;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoCreateRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoPageRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoUpdateRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceInfoInfoResponse;
import cn.sinozg.applet.biz.device.vo.response.DeviceInfoPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PageUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 设备信息表 服务实现类
 * @author xieyubin
 * @since 2026-12-18 14:02:30
 */
@Service
public class DeviceInfoServiceImpl extends ServiceImpl<DeviceInfoMapper, DeviceInfo> implements DeviceInfoService {

    @Resource
    private DeviceInfoMapper mapper;

    @Resource
    private DeviceExtService deviceExtService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createInfo(DeviceInfoCreateRequest params) {
        DeviceInfo entity = PojoUtil.copyBean(params, DeviceInfo.class);
        this.save(entity);
        DeviceExt ext = new DeviceExt();
        ext.setDid(entity.getId());
        ext.setSn(params.getSn());
        deviceExtService.save(ext);
    }

    @Override
    public DeviceInfoInfoResponse getInfoById(String id) {
        DeviceInfo entity = this.infoById(id);
        return PojoUtil.copyBean(entity, DeviceInfoInfoResponse.class);
    }

    @Override
    public void deleteInfo(String id) {
        DeviceInfo dbInfo = this.infoById(id);
        this.removeById(dbInfo.getId());
        deviceExtService.remove(new LambdaUpdateWrapper<DeviceExt>().eq(DeviceExt::getDid, dbInfo.getId()));
    }

    @Override
    public void updateInfo(DeviceInfoUpdateRequest params) {
        this.infoById(params.getId());
        DeviceInfo entity = PojoUtil.copyBean(params, DeviceInfo.class);
        this.updateById(entity);
    }

    @Override
    public BasePageResponse<List<DeviceInfoPageResponse>> pageInfo(PagingRequest page, DeviceInfoPageRequest params) {
        PageUtil<DeviceInfoPageResponse, DeviceInfoPageRequest> pu = mapper::pageInfo;
        return pu.page(page, params);
    }

    /**
     * 查询详情
     * @param id 主键id
     * @return 实体对象
     */
    private DeviceInfo infoById(String id){
        DeviceInfo entity = this.getById(id);
        if (entity == null) {
            throw new AppException("未找到设备信息！");
        }
        return entity;
    }
}
