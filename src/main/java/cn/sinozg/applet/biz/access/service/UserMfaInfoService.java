package cn.sinozg.applet.biz.access.service;

import cn.sinozg.applet.biz.access.entity.UserMfaInfo;
import com.baomidou.mybatisplus.spring.service.IService;

/**
 * 用户授权信息 服务类
 * @author xieyubin
 * @since 2026-11-10 22:44:49
 */
public interface UserMfaInfoService extends IService<UserMfaInfo> {

    boolean enableMfa (String uid);

    String userSecretKey(String userId);

    void saveUserMfa (String userId, String secretKey, Boolean enable);
}
