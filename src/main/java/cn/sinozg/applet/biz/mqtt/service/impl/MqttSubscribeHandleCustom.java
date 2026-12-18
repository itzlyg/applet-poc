/*
 * Copyright (C) 2020-2026, Xie YuBin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package cn.sinozg.applet.biz.mqtt.service.impl;

import cn.sinozg.applet.biz.mqtt.enums.MqttType;
import cn.sinozg.applet.mq.mq.MqProducer;
import cn.sinozg.applet.mqtt.context.MqttContext;
import cn.sinozg.applet.mqtt.model.MqttSubscribeMq;
import cn.sinozg.applet.mqtt.service.impl.SubscribeHandleCommonService;
import io.vertx.core.buffer.Buffer;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * 全部都是自己去实现。不再走框架的消息中间件，直接处理<br/>
 * 如果只是想通过这步处理中间过程，可以再把消息转发给框架层的消息中间件，和正常一样
 * @author xieyubin
 * @since 2026-12-11 21:36:56
 */
@Slf4j
@Service
public class MqttSubscribeHandleCustom extends SubscribeHandleCommonService {
    /**
     * 构造器
     *
     * @param mqttMqProducer 生产者
     */
    public MqttSubscribeHandleCustom(@Qualifier(MqttContext.PRODUCER_NAME) MqProducer<MqttSubscribeMq> mqttMqProducer) {
        super(mqttMqProducer);
    }

    @Override
    public void handleMqttPayload(Map<String, Object> headers, Buffer message) {
        String topic = MapUtils.getString(headers, MqttContext.TOPIC_NAME);
        String payload = decode(message);
        log.info("自定义的方式实现，不再走框架的消息中间件: 主题：{}，消息为：{}", topic, payload);
        publish(payload, headers);
    }

    @Override
    public String handlerName() {
        return MqttType.IP_CUSTOM.getHandlerName();
    }
}
