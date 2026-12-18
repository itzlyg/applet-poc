package cn.sinozg.applet.biz.kafka.mapper;

import cn.sinozg.applet.biz.kafka.entity.KafkaMessageTrace;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * Kafka消息轨迹 Mapper 接口
 * @author xieyubin
 * @since 2026-12-15 22:01:11
 */
public interface KafkaMessageTraceMapper extends BaseMapper<KafkaMessageTrace> {

    /**
     * 根据消息ID查询消息轨迹
     *
     * @param messageId 消息ID
     * @return 消息轨迹信息
     */
    KafkaMessageTrace selectByMessageId(@Param("messageId") String messageId);
}
