package cn.sinozg.applet.biz.mqtt.strategy;

import cn.sinozg.applet.biz.mqtt.enums.MqttType;
import cn.sinozg.applet.mqtt.model.EventMqttDataParams;
import cn.sinozg.applet.mqtt.subscribe.AbstractEventStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 所有的流程都自己去实现
 * @author xieyubin
 * @since 2026-11-12 13:23:14
 */
@Slf4j
@Service
public class EventStrategyCustom extends AbstractEventStrategy<String> {

    @Override
    public String eventType() {
        return MqttType.IP_CUSTOM.getEventType();
    }

    @Override
    public void eventHandle(EventMqttDataParams<String> params) {
        log.info("全部自己实现 topic :{}, 类型为：{}, 消息为: {}", params.getTopic(), params.getEventType(), params.getData());
    }
}
