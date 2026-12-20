package cn.sinozg.applet.common.properties;

import cn.sinozg.applet.common.constant.Constants;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 系统变量配置 不要使用@Value("${}的方式注入
 * @author xieyubin
 * @since 2024-08-23 16:51:11
 */
@Data
@Component
@ConfigurationProperties(prefix = Constants.APP_PREFIX)
public class AppProperties {

    private String modbusHost;
    private Integer modbusPort;
    private String rocksPath;
}
