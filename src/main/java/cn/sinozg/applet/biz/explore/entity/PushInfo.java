package cn.sinozg.applet.biz.explore.entity;

import cn.sinozg.applet.biz.explore.vo.model.PushInfoData;
import cn.sinozg.applet.common.annotation.JsonField;
import cn.sinozg.applet.common.annotation.OptLogField;
import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 推送信息表
 * @author xieyubin
 * @since 2026-12-18 17:17:59
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_push_info")
@Schema(name = "PushInfo", description = "推送信息")
public class PushInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @OptLogField(id = true)
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 推送类型 */
    @OptLogField(desc = "推送")
    @Schema(description = "推送类型")
    @TableField("push_type")
    private String pushType;

    /** 推送具体信息 */
    @OptLogField
    @JsonField
    @Schema(description = "推送具体信息")
    @TableField("push_data")
    private PushInfoData pushData;

    /** 总数 */
    @OptLogField
    @Schema(description = "总数")
    @TableField("total_num")
    private Integer totalNum;

    /** 平均价格 */
    @OptLogField
    @Schema(description = "平均价格")
    @TableField("avg_price")
    private BigDecimal avgPrice;
}
