package cn.sinozg.applet.biz.access.service;

/**
 *
 * @author xieyubin
 * @since 2026-11-10 23:00:19
 */
public interface MfaService {

    /**
     * 二次验证的状态
     * @return
     */
    boolean mfaStatus();

    /**
     * 用户验证码
     * @return 验证码
     */
    String userQrCode();

    /**
     * 设置 开启用户MFA
     * @param code 验证码
     */
    void setting(int code);

    /**
     * 二次验证校验
     * @param userId 用户ID
     * @param code 验证码
     * @return 密钥
     */
    String checkCode(String userId, int code);

    /**
     * 关闭 用户MFA
     */
    void close();
}
