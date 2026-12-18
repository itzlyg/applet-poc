package cn.sinozg.applet.biz.kafka.service;

import cn.sinozg.applet.biz.kafka.entity.KafkaMessageTrace;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import com.baomidou.mybatisplus.spring.service.IService;

/**
 * Kafka消息轨迹 服务类
 * @author xieyubin
 * @since 2026-12-15 22:01:11
 */
public interface KafkaMessageTraceService extends IService<KafkaMessageTrace> {

    /**
     * 记录消息发送前的轨迹
     * @param message 消息实体
     * @param topic 主题
     * @return 消息轨迹ID
     */
    String recordBeforeSend(KafkaMessageEntity message, String topic);
    /**
     * 记录消息发送成功的轨迹
     * @param messageId 消息ID
     * @param partition 分区
     * @param offset 偏移量
     * @param errorMsg 错误信息
     */
    void recordSend(String messageId, Integer partition, Long offset, String errorMsg);

    /**
     * 记录消息消费的轨迹
     * @param messageId 消息ID
     * @param partition 分区
     * @param offset 偏移量
     * @param errorMsg 错误信息
     */
    void recordConsume(String messageId, int partition, long offset, String errorMsg);

    /**
     * 消息是否被消费过
     * @param messageId 消息ID
     * @return 是否消费
     */
    boolean consumeSuccess(String messageId);
}
