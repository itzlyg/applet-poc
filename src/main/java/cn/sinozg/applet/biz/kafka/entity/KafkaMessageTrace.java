package cn.sinozg.applet.biz.kafka.entity;

import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * kafka消息轨迹表
 * @author xieyubin
 * @since 2026-12-15 22:14:14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_kafka_message_trace")
@Schema(name = "KafkaMessageTrace", description = "Kafka消息轨迹")
public class KafkaMessageTrace extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 消息ID */
    @Schema(description = "消息ID")
    @TableField("message_id")
    private String messageId;

    /** 主题 */
    @Schema(description = "主题")
    @TableField("topic")
    private String topic;

    /** 业务类型 */
    @Schema(description = "业务类型")
    @TableField("biz_type")
    private String bizType;

    /** 业务ID */
    @Schema(description = "业务ID")
    @TableField("biz_id")
    private String bizId;

    /** 消息内容 */
    @Schema(description = "消息内容")
    @TableField("content")
    private String content;

    /** 发送时间 */
    @Schema(description = "发送时间")
    @TableField("send_time")
    private LocalDateTime sendTime;

    /** 分区 */
    @Schema(description = "分区")
    @TableField("send_partition")
    private Integer sendPartition;

    /** 偏移量 */
    @Schema(description = "偏移量")
    @TableField("send_offset")
    private Long sendOffset;

    /** 发送状态;00待发送，01-发送成功，02-发送失败 */
    @Schema(description = "发送状态;00待发送，01-发送成功，02-发送失败")
    @TableField("send_status")
    private String sendStatus;

    /** 发送错误信息 */
    @Schema(description = "发送错误信息")
    @TableField("send_error_msg")
    private String sendErrorMsg;

    /** 消费时间 */
    @Schema(description = "消费时间")
    @TableField("consume_time")
    private LocalDateTime consumeTime;

    /** 消费分区 */
    @Schema(description = "消费分区")
    @TableField("consume_partition")
    private Integer consumePartition;

    /** 消费偏移量 */
    @Schema(description = "消费偏移量")
    @TableField("consume_offset")
    private Long consumeOffset;

    /** 消费状态 */
    @Schema(description = "消费状态")
    @TableField("consume_status")
    private String consumeStatus;

    /** 消费错误信息 */
    @Schema(description = "消费错误信息")
    @TableField("consume_error_msg")
    private String consumeErrorMsg;
}
