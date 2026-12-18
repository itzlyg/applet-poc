package cn.sinozg.applet.common.constant;

/**
 * redis key 常量
 * @author xieyubin
 * @since 2023-05-11 21:57:11
 */
public class RedisKey extends BaseRedisKeys {
    /** 上报记录 */
    public static final String ALERT_RANK = REDIS_PREFIX + "alert_rank:%s:%s";
}