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

package cn.sinozg.applet.biz.kafka;

import cn.sinozg.applet.biz.kafka.constant.KafkaConstant;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaParams;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.JsonUtil;
import cn.sinozg.applet.common.utils.SnowFlake;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author xieyubin
 * @since 2026-12-19 20:52:04
 */
@Slf4j
public class MqUtil {

    /**
     * 构建参数
     * @param params 参数
     * @param kp 其他参数
     * @return 参数
     * @param <T> 类型
     */
    public static <T> KafkaMessageParams<T> buildParams(T params, KafkaParams kp) {
        List<KafkaMessageParams<T>> list = buildParams(Collections.singletonList(params), kp);
        return list.getFirst();
    }

    /**
     * 构建参数
     * @param list 集合
     * @param kp 其他参数
     * @return 参数集合
     * @param <T> 类型
     */
    public static <T> List<KafkaMessageParams<T>> buildParams(List<T> list, KafkaParams kp) {
        if (CollectionUtils.isEmpty(list)) {
            throw new AppException("参数为空！");
        }
        // 此处 禁用掉 UserUtil.uid(); UserUtil.tenantId();
        String uid = null;
        String tid = null;
        boolean isDelay = kp.delay() != null && kp.delay() > 0;
        String topic = kp.topic();
        if (isDelay) {
            topic = KafkaConstant.TOPIC_DELAY_MSG;
        }
        List<KafkaMessageParams<T>> params = new ArrayList<>();
        for (T t : list) {
            KafkaMessageParams<T> p = new KafkaMessageParams<>();
            p.setTopic(topic);
            p.setId(SnowFlake.genId());
            p.setUid(uid);
            p.setTenantId(tid);
            p.setBizId(kp.bizId());
            p.setBizType(kp.bizType());
            if (isDelay) {
                p.setDelay(kp.delay());
            }
            p.setMessage(t);
            params.add(p);
        }
        return params;
    }

    public static <T> KafkaMessageParams<T> receiveToParams (KafkaMessageParams<T> params){
        if (params == null) {
            log.error("解析参数失败！");
            return null;
        }
        String topic = params.getTopic();
        if (StringUtils.isBlank(topic)) {
            log.error("topic 不能为空, 抛弃异常Kafka消息: {}", JsonUtil.toJson(params));
            return null;
        }
        T data = params.getMessage();
        if (data == null) {
            log.error("message 不能为空, 抛弃异常Kafka消息: {}", JsonUtil.toJson(params));
            // 为当前线程设置 租户信息 用户信息
            return null;
        }
        log.info("Kafka消费者topic {} 接收到的消息：{}", topic, JsonUtil.toJson(params));
        return params;
    }
}
