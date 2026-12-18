package cn.sinozg.applet.biz.explore.entity;

import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 推送日志表
 * @author xieyubin
 * @since 2026-12-18 16:47:11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_push_log")
@Schema(name = "PushLog", description = "推送日志")
public class PushLog extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 推送ID */
    @Schema(description = "推送ID")
    @TableField("push_id")
    private String pushId;

    /** 推送类型 */
    @Schema(description = "推送类型")
    @TableField("push_type")
    private String pushType;

    /** 摘要 */
    @Schema(description = "摘要")
    @TableField("summary")
    private String summary;

    /** 文本信息 */
    @Schema(description = "文本信息")
    @TableField("content")
    private String content;

    /** 状态 */
    @Schema(description = "状态")
    @TableField("status")
    private Integer status;
}
