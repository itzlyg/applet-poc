package cn.sinozg.applet.biz.device.entity;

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
 * 设备扩展表表
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_dev_device_ext")
@Schema(name = "DeviceExt", description = "设备扩展表")
public class DeviceExt extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 设备ID */
    @Schema(description = "设备ID")
    @TableField("did")
    private String did;

    /** SN码 */
    @Schema(description = "SN码")
    @TableField("sn")
    private String sn;

    /** 最后心跳时间 */
    @Schema(description = "最后心跳时间")
    @TableField("last_heartbeat")
    private LocalDateTime lastHeartbeat;
}
