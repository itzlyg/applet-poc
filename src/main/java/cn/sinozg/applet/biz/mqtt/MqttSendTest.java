package cn.sinozg.applet.biz.mqtt;

import cn.sinozg.applet.mqtt.service.MqttSendService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

/**
 * mqtt消息发送测试
 * @author xieyubin
 * @since 2026-09-25 11:45:51
 */
@Slf4j
@Component
public class MqttSendTest {

    @Lazy
    @Resource(name = "tslMqttServer")
    private MqttSendService tslMqttSendServer;

    @Lazy
    @Resource(name = "ipMqttServer")
    private MqttSendService ipMqttSendService;

    @Lazy
    @Resource
    private MqttSendService mqttSendService;

    public void send(Boolean tsl, String topic, String msg) {
        String name = mqttSendService.getClass().getSimpleName();
        if (tsl == null) {
            log.info("默认为：is null, default name {}", name);
            mqttSendService.send(topic, msg);
        } else if (tsl) {
            log.info("默认为：TSL发送 ");
            tslMqttSendServer.send(topic, msg);
        } else {
            log.info("默认为：远程服务 ");
            ipMqttSendService.send(topic, msg);
        }
    }
}
