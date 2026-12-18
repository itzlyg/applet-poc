package cn.sinozg.applet.biz.device.vo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * @author xieyubin
 * @since 2026-12-18 16:48:13
 */
@Getter
public class HandAlertRecordCollector {

    @Schema(description = "需要删除的流水和记录")
    private final List<AlertDeleteInfo> delList;

    @Schema(description = "需要新增或者修改的记录")
    private final List<DeviceAttributeAlert> addList;

    public HandAlertRecordCollector() {
        this.delList = new ArrayList<>();
        this.addList = new ArrayList<>();
    }

    public void del (AlertDeleteInfo delInfo){
        this.delList.add(delInfo);
    }

    public void add (DeviceAttributeAlert alert){
        this.addList.add(alert);
    }
}
