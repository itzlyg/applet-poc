package cn.sinozg.applet.biz.device.vo.response;

import cn.sinozg.applet.common.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 设备信息表表 分页返回参数
 * @author xieyubin
 * @since 2026-12-18 14:02:30
 */
@Data
@Schema(name = "DeviceInfoPageResponse", description = "设备信息表 分页返回参数")
public class DeviceInfoPageResponse implements Serializable {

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

    /** 创建时间 */
    @Schema(description = "创建时间")
    @JsonFormat(pattern = DateUtil.YYYY_MM_DD_HH_MM_SS)
    private LocalDateTime createdTime;
}
