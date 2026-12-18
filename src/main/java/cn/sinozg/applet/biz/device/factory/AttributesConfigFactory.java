package cn.sinozg.applet.biz.device.factory;

import cn.sinozg.applet.biz.device.vo.model.AlertAttributeConfig;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

/**
 * 缓存设置
 * @author xieyubin
 * @since 2026-12-18 11:44:11
 */
public class AttributesConfigFactory {

    private static Map<String, String> DEVICE_TYPE_MAP;

    private static Map<String, Map<String, AlertAttributeConfig>> CONFIG_MAP;

    private AttributesConfigFactory() {}

    public static Map<String, AlertAttributeConfig> deviceConfigMap(String deviceId) {
        if (StringUtils.isNotBlank(deviceId) && CONFIG_MAP != null && DEVICE_TYPE_MAP != null) {
            String deviceType = DEVICE_TYPE_MAP.get(deviceId);
            if (deviceType != null) {
                return CONFIG_MAP.get(deviceType);
            }
        }
        return null;
    }

    public static void refreshData(Map<String, Map<String, AlertAttributeConfig>> config, Map<String, String> deviceTypeMap) {
        CONFIG_MAP = config;
        DEVICE_TYPE_MAP = deviceTypeMap;
    }
}
