package cn.sinozg.applet.biz.device.service.impl;

import cn.sinozg.applet.biz.device.entity.DeviceExt;
import cn.sinozg.applet.biz.device.mapper.DeviceExtMapper;
import cn.sinozg.applet.biz.device.service.DeviceExtService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 设备扩展表 服务实现类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Service
public class DeviceExtServiceImpl extends ServiceImpl<DeviceExtMapper, DeviceExt> implements DeviceExtService {

    @Resource
    private DeviceExtMapper mapper;
}
