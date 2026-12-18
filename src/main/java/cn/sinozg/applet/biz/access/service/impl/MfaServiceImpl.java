package cn.sinozg.applet.biz.access.service.impl;

import cn.sinozg.applet.biz.access.MfaUtil;
import cn.sinozg.applet.biz.access.service.MfaService;
import cn.sinozg.applet.biz.access.service.UserMfaInfoService;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.UserUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 * @author xieyubin
 * @since 2026-11-10 22:59:44
 */
@Slf4j
@Service
public class MfaServiceImpl implements MfaService {

    @Resource
    private UserMfaInfoService userMfaInfoService;

    @Override
    public boolean mfaStatus() {
        String userId = UserUtil.uid();
        return userMfaInfoService.enableMfa(userId);
    }

    @Override
    public String userQrCode() {
        String userId = UserUtil.uid();
        return MfaUtil.createQrCode(userId, 200);
    }

    @Override
    public void setting(int code) {
        String userId = UserUtil.uid();
        String secretKey = checkCode(userId, code);
        userMfaInfoService.saveUserMfa(userId, secretKey, true);
    }

    @Override
    public String checkCode(String userId, int code) {
        String secretKey = userMfaInfoService.userSecretKey(userId);
        boolean success = MfaUtil.authorize(secretKey, code);
        if (!success) {
            throw new AppException("验证失败！");
        }
        return secretKey;
    }

    @Override
    public void close() {
        String userId = UserUtil.uid();
        userMfaInfoService.saveUserMfa(userId, null, false);
    }
}
