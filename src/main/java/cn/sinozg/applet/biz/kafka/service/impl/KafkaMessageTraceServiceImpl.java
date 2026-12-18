package cn.sinozg.applet.biz.kafka.service.impl;

import cn.sinozg.applet.biz.kafka.entity.KafkaMessageTrace;
import cn.sinozg.applet.biz.kafka.mapper.KafkaMessageTraceMapper;
import cn.sinozg.applet.biz.kafka.service.KafkaMessageTraceService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.common.constant.Constants;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Kafka消息轨迹 服务实现类
 * @author xieyubin
 * @since 2026-12-15 22:01:11
 */
@Slf4j
@Service
public class KafkaMessageTraceServiceImpl extends ServiceImpl<KafkaMessageTraceMapper, KafkaMessageTrace> implements KafkaMessageTraceService {

    @Resource
    private KafkaMessageTraceMapper mapper;

    /**
     * 记录消息发送前的轨迹
     *
     * @param message 消息实体
     * @param topic 主题
     * @return 消息轨迹ID
     */
    @Override
    public String recordBeforeSend(KafkaMessageEntity message, String topic) {
        Objects.requireNonNull(message, "消息实体不能为空");
        KafkaMessageTrace trace = new KafkaMessageTrace();
        trace.setMessageId(message.getMessageId());
        trace.setTopic(topic);
        trace.setBizType(message.getBizType());
        trace.setBizId(message.getBizId());
        trace.setContent(message.getContent());
        // 待发送
        trace.setSendStatus(Constants.STATUS_00);
        mapper.insert(trace);
        log.info("记录消息发送前轨迹，消息ID：{}，轨迹ID：{} ", message.getMessageId(), trace.getId());
        return trace.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recordSend(String messageId, Integer partition, Long offset, String errorMsg) {
        KafkaMessageTrace trace = infoByMsgId(messageId);
        if (trace == null) {
            return;
        }
        boolean success = StringUtils.isBlank(errorMsg) && partition != null;
        trace.setSendTime(LocalDateTime.now());
        // 发送成功
        trace.setSendStatus(success ? Constants.STATUS_01 : Constants.STATUS_02);
        if (success) {
            trace.setSendPartition(partition);
            trace.setSendOffset(offset);
        } else {
            trace.setSendErrorMsg(errorMsg);
        }
        mapper.updateById(trace);
        log.info("记录消息发送{}轨迹，消息ID：{}", success ? "成功" : "失败", messageId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recordConsume(String messageId, int partition, long offset, String errorMsg) {
        KafkaMessageTrace trace = infoByMsgId(messageId);
        if (trace == null) {
            return;
        }
        trace.setConsumeTime(LocalDateTime.now());
        boolean success = StringUtils.isBlank(errorMsg);
        // 消费成功 消费失败
        trace.setConsumeStatus(success ? Constants.STATUS_01 : Constants.STATUS_02);
        trace.setConsumePartition(partition);
        trace.setConsumeOffset(offset);
        mapper.updateById(trace);
        log.info("记录消息消费{}轨迹，消息ID：{}", success ? "成功" : "失败", messageId);
    }

    /**
     * 消息是否被消费过
     * @param messageId 消息ID
     * @return 是否消费
     */
    @Override
    public boolean consumeSuccess(String messageId) {
        KafkaMessageTrace trace = infoByMsgId(messageId);
        if (trace != null && Strings.CI.equals(trace.getConsumeStatus(), Constants.STATUS_01)) {
            log.info("消息已经处理过，消息ID：{}", messageId);
            return true;
        }
        return false;
    }

    /**
     * 查询详情
     * @param messageId 消息id
     * @return 实体对象
     */
    private KafkaMessageTrace infoByMsgId(String messageId){
        KafkaMessageTrace entity = mapper.selectByMessageId(messageId);
        if (entity == null) {
            log.warn("未找到消息轨迹，消息ID：{}", messageId);
        }
        return entity;
    }
}
