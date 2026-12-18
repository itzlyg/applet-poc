package cn.sinozg.applet.biz.mqtt.strategy;

import cn.sinozg.applet.biz.mqtt.enums.MqttType;
import cn.sinozg.applet.mqtt.model.EventMqttDataParams;
import cn.sinozg.applet.mqtt.model.MqttSubscribeMq;
import cn.sinozg.applet.mqtt.subscribe.AbstractTopicStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 自己实现全链路
 * @author xieyubin
 * @since 2026-11-12 13:26:55
 */
@Slf4j
@Service
public class TopicStrategyCustom implements AbstractTopicStrategy<String> {

    @Override
    public String handlerName() {
        return MqttType.IP_CUSTOM.getHandlerName();
    }

    @Override
    public EventMqttDataParams<String> beforeEvent(MqttSubscribeMq params) {
        String payload = params.getPayload();
        EventMqttDataParams<String> result = new EventMqttDataParams<>();
        result.setPayload(payload);
        result.setTopic(params.getTopic());
        log.info("IP_CUSTOM TopicStrategyCustom ... ");
        result.setEventType(MqttType.IP_CUSTOM.getEventType());
        result.setData(payload);
        return result;
    }
}
