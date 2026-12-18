package cn.sinozg.applet.biz.mqtt.strategy;

import cn.sinozg.applet.mqtt.model.EventMqttDataParams;
import cn.sinozg.applet.mqtt.subscribe.AbstractEventStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 默认实现，使用框架自己的，业务只需要实现这个
 * @author xieyubin
 * @since 2026-11-12 13:21:44
 */
@Slf4j
@Service
public class EventStrategyDefault extends AbstractEventStrategy<String> {

    @Override
    public void eventHandle(EventMqttDataParams<String> params) {
        log.info("默认实现 topic :{}, 类型为：{}, 消息为: {}", params.getTopic(), params.getEventType(), params.getData());
    }
}
