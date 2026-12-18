package cn.sinozg.applet.biz.device.scheduled;

import cn.sinozg.applet.biz.device.service.DeviceAlertRecordService;
import cn.sinozg.applet.common.runner.BaseScheduling;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * @author xieyubin
 * @since 2026-12-18 19:32:11
 */
@Component
public class DeviceAlertScheduling extends BaseScheduling {

    @Resource
    private DeviceAlertRecordService deviceAlertRecordService;

    @Override
    public void setParams() {
        this.cron = "0 0/1 * * * ?";
    }

    @Override
    public void execute() {
        deviceAlertRecordService.handAlertRecord(2);
    }
}
