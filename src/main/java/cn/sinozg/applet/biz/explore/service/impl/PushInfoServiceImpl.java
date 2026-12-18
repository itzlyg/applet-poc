package cn.sinozg.applet.biz.explore.service.impl;

import cn.sinozg.applet.biz.explore.entity.PushInfo;
import cn.sinozg.applet.biz.explore.mapper.PushInfoMapper;
import cn.sinozg.applet.biz.explore.service.PushInfoService;
import cn.sinozg.applet.biz.explore.vo.request.PushInfoCreateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushInfoUpdateRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PojoUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 推送信息 服务实现类
 * @author xieyubin
 * @since 2026-12-18 17:17:59
 */
@Service
public class PushInfoServiceImpl extends ServiceImpl<PushInfoMapper, PushInfo> implements PushInfoService {

    @Resource
    private PushInfoMapper mapper;

    @Override
    public void createInfo(PushInfoCreateRequest params) {
        PushInfo entity = PojoUtil.copyBean(params, PushInfo.class);
        this.save(entity);
    }

    @Override
    public void deleteInfo(String id) {
        PushInfo dbInfo = this.infoById(id);
        this.removeById(dbInfo.getId());
    }

    @Override
    public void updateInfo(PushInfoUpdateRequest params) {
        this.infoById(params.getId());
        PushInfo entity = PojoUtil.copyBean(params, PushInfo.class);
        this.updateById(entity);
    }

    /**
     * 查询详情
     * @param id 主键id
     * @return 实体对象
     */
    private PushInfo infoById(String id){
        PushInfo entity = this.getById(id);
        if (entity == null) {
            throw new AppException("未找到推送信息！");
        }
        return entity;
    }
}
