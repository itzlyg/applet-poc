package cn.sinozg.applet.biz.device.vo.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 设备信息表表 详情返回信息
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Data
@Schema(name = "DeviceInfoInfoResponse", description = "设备信息表 详情返回信息")
public class DeviceInfoInfoResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /** 主键id */
    @Schema(description = "主键id")
    private String id;

    /** ICC ID */
    @Schema(description = "ICC ID")
    private String iccid;

    /** IMEI编号 */
    @Schema(description = "IMEI编号")
    private String imeiCode;

    /** SN码 */
    @Schema(description = "SN码")
    private String sn;

    /** 设备名称 */
    @Schema(description = "设备名称")
    private String deviceName;

    /** 设备类型 */
    @Schema(description = "设备类型")
    private String deviceType;

    /** 设备型号 */
    @Schema(description = "设备型号")
    private String deviceModel;

    /** 安装位置 */
    @Schema(description = "安装位置")
    private String location;

    /** 网关ID */
    @Schema(description = "网关ID")
    private String gatewayId;

    /** 绑定用户 */
    @Schema(description = "绑定用户")
    private String bindUser;

    /** 设备状态 */
    @Schema(description = "设备状态")
    private String deviceStatus;

}
