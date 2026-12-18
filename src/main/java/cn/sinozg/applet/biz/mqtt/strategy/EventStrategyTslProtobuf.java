package cn.sinozg.applet.biz.mqtt.strategy;

import cn.sinozg.applet.biz.mqtt.enums.MqttType;
import cn.sinozg.applet.biz.mqtt.model.MqttProtobuf;
import cn.sinozg.applet.mqtt.model.EventMqttDataParams;
import cn.sinozg.applet.mqtt.subscribe.AbstractEventStrategy;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Service;

/**
 * 消费 TSL 模式下的 Protobuf格式的信息
 * @author xieyubin
 * @since 2026-09-26 18:30:00
 */
@Slf4j
@Service
public class EventStrategyTslProtobuf extends AbstractEventStrategy<String> {

    @Override
    public String eventType() {
        return MqttType.TSL_PROTOBUF.getEventType();
    }

    @Override
    public void eventHandle(EventMqttDataParams<String> params) {
        try {
            byte[] bytes = Base64.decodeBase64(params.getPayload());
            MqttProtobuf.Command cmd = MqttProtobuf.Command.parseFrom(bytes);
            log.info("eventHandle {}，{}, {}", cmd.getDeviceId(), cmd.getActionCode(), cmd.getParams());
            log.info("topic :{}, 类型为：{}", params.getTopic(), params.getEventType());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }
}
