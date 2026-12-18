package cn.sinozg.applet.biz.access.service.impl;

import cn.sinozg.applet.biz.access.entity.UserMfaInfo;
import cn.sinozg.applet.biz.access.mapper.UserMfaInfoMapper;
import cn.sinozg.applet.biz.access.service.UserMfaInfoService;
import cn.sinozg.applet.biz.access.vo.request.UserMfaByUidRequest;
import cn.sinozg.applet.common.constant.Constants;
import cn.sinozg.applet.common.exception.AppException;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.springframework.stereotype.Service;

/**
 * 用户授权信息 服务实现类
 * @author xieyubin
 * @since 2026-11-10 22:44:49
 */
@Service
public class UserMfaInfoServiceImpl extends ServiceImpl<UserMfaInfoMapper, UserMfaInfo> implements UserMfaInfoService {

    @Resource
    private UserMfaInfoMapper mapper;

    @Override
    public boolean enableMfa(String userId) {
        UserMfaInfo entity = mfaByUid(userId, false);
        return Strings.CS.equals(entity.getMfaEnable(), Constants.STATUS_01);
    }

    @Override
    public String userSecretKey(String userId) {
        UserMfaInfo entity = mfaByUid(userId, true);
        return entity.getSecretSey();
    }

    @Override
    public void saveUserMfa(String userId, String secretKey, Boolean enable) {
        UserMfaInfo entity = mfaByUid(userId, false);
        UserMfaInfo update = new UserMfaInfo();
        update.setId(entity.getId());
        if (StringUtils.isNotBlank(secretKey)) {
            update.setMfaEnable(Constants.STATUS_01);
            update.setSecretSey(secretKey);
        }
        if (enable != null ) {
            update.setMfaEnable(enable ? Constants.STATUS_01 : Constants.STATUS_02);
            if (!enable) {
                update.setSecretSey(StringUtils.EMPTY);
            }
        }
        this.updateById(update);
    }

    private UserMfaInfo mfaByUid(String uid, boolean enable) {
        UserMfaByUidRequest params = new UserMfaByUidRequest();
        params.setUid(uid);
        if (enable) {
            params.setMfaEnable(Constants.STATUS_01);
        }
        UserMfaInfo entity = mapper.userMfaByUid(params);
        if (entity == null) {
            throw new AppException("未找到用户授权信息！");
        }
        return entity;
    }
}
