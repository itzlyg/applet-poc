package cn.sinozg.applet.biz.access.service.impl;

import cn.sinozg.applet.biz.access.service.UserMfaInfoService;
import com.warrenstrange.googleauth.ICredentialRepository;
import jakarta.annotation.Resource;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 * @author xieyubin
 * @since 2026-11-10 22:57:21
 */
@Slf4j
@Service
public class CredentialRepositoryImpl implements ICredentialRepository {

    @Resource
    private UserMfaInfoService userMfaInfoService;

    @Override
    public String getSecretKey(String userId) {
        return userMfaInfoService.userSecretKey(userId);
    }

    @Override
    public void saveUserCredentials(String userId, String secretKey, int validationCode, List<Integer> scratchCodes) {
        userMfaInfoService.saveUserMfa(userId, secretKey, null);
    }
}
