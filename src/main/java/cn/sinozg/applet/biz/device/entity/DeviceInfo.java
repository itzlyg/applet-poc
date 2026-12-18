package cn.sinozg.applet.biz.device.entity;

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
 * 设备信息表表
 * @author xieyubin
 * @since 2026-12-18 14:02:30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_dev_device_info")
@Schema(name = "DeviceInfo", description = "设备信息表")
public class DeviceInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键id */
    @Schema(description = "主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** ICC ID */
    @Schema(description = "ICC ID")
    @TableField("iccid")
    private String iccid;

    /** IMEI编号 */
    @Schema(description = "IMEI编号")
    @TableField("imei_code")
    private String imeiCode;

    /** SN码 */
    @Schema(description = "SN码")
    @TableField("sn")
    private String sn;

    /** 设备名称 */
    @Schema(description = "设备名称")
    @TableField("device_name")
    private String deviceName;

    /** 设备类型 */
    @Schema(description = "设备类型")
    @TableField("device_type")
    private String deviceType;

    /** 设备型号 */
    @Schema(description = "设备型号")
    @TableField("device_model")
    private String deviceModel;

    /** 安装位置 */
    @Schema(description = "安装位置")
    @TableField("location")
    private String location;

    /** 网关ID */
    @Schema(description = "网关ID")
    @TableField("gateway_id")
    private String gatewayId;

    /** 绑定用户 */
    @Schema(description = "绑定用户")
    @TableField("bind_user")
    private String bindUser;

    /** 设备状态 */
    @Schema(description = "设备状态")
    @TableField("device_status")
    private String deviceStatus;
}
