package cn.sinozg.applet.common.utils;

import java.util.LinkedList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.rng.UniformRandomProvider;
import org.apache.commons.rng.simple.RandomSource;

/**
 * 其他工具类
 * @author xieyubin
 * @since 2024-11-01 21:21:11
 */
@Slf4j
public class BizUtil {

    /*** 算法模式 128 普通即可，在64位服务器上可以使用 XO_SHI_RO_256_PP模式 */
    private static final UniformRandomProvider RNG = RandomSource.XO_RO_SHI_RO_128_PP.create();

    /**
     * 取2位数的随机码
     * @param bound 最大数
     * @return 随机码
     */
    public static String nextCode (int bound){
        return String.format("%02d", endInt(bound));
    }

    /**
     * 从1 开始取随机数
     * @param bound 最大
     * @return 随机数
     */
    public static int endInt(int bound) {
        return nextInt(1, bound);
    }

    public static int nextInt(int n){
        return RNG.nextInt(n);
    }

    public static int nextInt(int origin, int bound){
        return RNG.nextInt(origin, bound);
    }

    public static double nextDouble(double origin, double bound){
        return RNG.nextDouble(origin, bound);
    }

    public static float nextFloat(float origin, float bound){
        return RNG.nextFloat(origin, bound);
    }
}
