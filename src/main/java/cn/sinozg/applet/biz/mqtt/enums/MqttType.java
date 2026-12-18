package cn.sinozg.applet.biz.mqtt.enums;

import cn.sinozg.applet.mqtt.context.MqttContext;
import lombok.Getter;

/**
 *
 * @author xieyubin
 * @since 2026-11-12 13:45:20
 */
@Getter
public enum MqttType {

    TSL_PROTOBUF("tslMqttServer", "tslProtobufTopic", "tsl_protobuf", "使用TSL且使用protobuf编码"),

    IP_DEFAULT("ipMqttServer", "defaultTopic", MqttContext.DEFAULT_EVENT_TYPE, "ip的方式，默认使用框架的实现"),

    IP_CUSTOM("ipMqttServer", "customTopic", "custom", "ip的方式，从订阅到消费全部自己实现"),
    ;

    private final String serviceName;

    private final String handlerName;

    private final String eventType;

    private final String desc;

    MqttType(String serviceName, String handlerName, String eventType, String desc) {
        this.serviceName = serviceName;
        this.handlerName = handlerName;
        this.eventType = eventType;
        this.desc = desc;
    }
}
