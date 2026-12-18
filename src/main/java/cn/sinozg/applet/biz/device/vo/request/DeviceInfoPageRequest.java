package cn.sinozg.applet.biz.device.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * 设备信息表表 分页请求参数
 * @author xieyubin
 * @since 2026-12-18 14:02:30
 */
@Data
@Schema(name = "DeviceInfoPageRequest", description = "设备信息表 分页请求参数")
public class DeviceInfoPageRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "开始时间 yyyy-MM-dd")
    private String beginTime;

    @Schema(description = "结束时间 yyyy-MM-dd")
    private String endTime;
}
