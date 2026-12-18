package cn.sinozg.applet.biz.mqtt.strategy;

import cn.sinozg.applet.biz.mqtt.enums.MqttType;
import cn.sinozg.applet.mqtt.model.EventMqttDataParams;
import cn.sinozg.applet.mqtt.model.MqttSubscribeMq;
import cn.sinozg.applet.mqtt.subscribe.AbstractTopicStrategy;
import org.springframework.stereotype.Service;

/**
 * tsl protobuf 消费者topic的处理
 * @author xieyubin
 * @since 2026-11-12 13:17:51
 */
@Service
public class TopicStrategyTslProtobuf implements AbstractTopicStrategy<String> {

    @Override
    public String handlerName() {
        return MqttType.TSL_PROTOBUF.getHandlerName();
    }

    @Override
    public EventMqttDataParams<String> beforeEvent(MqttSubscribeMq params) {
        String payload = params.getPayload();
        EventMqttDataParams<String> result = new EventMqttDataParams<>();
        result.setPayload(payload);
        result.setTopic(params.getTopic());
        result.setEventType(MqttType.TSL_PROTOBUF.getEventType());
        result.setData(payload);
        return result;
    }

}
