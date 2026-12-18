package cn.sinozg.applet.biz.device.service;

import cn.sinozg.applet.biz.device.entity.DeviceAlertRecord;
import cn.sinozg.applet.biz.device.vo.model.BaseDeviceAlertData;
import cn.sinozg.applet.biz.device.vo.model.DeviceAttributeAlertAdd;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.math.BigDecimal;
import java.util.List;

/**
 * 设备属性告警流水 服务类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
public interface DeviceAlertRecordService extends IService<DeviceAlertRecord> {

    /**
     * 新增单个属性上报
     * @param did 设备ID
     * @param attributeValue 属性值
     * @param curValue 上报值
     */
    void createAlertRecord (String did, String attributeValue, BigDecimal curValue);

    /**
     * 增加单个设备的多个属性上报
     * @param did 设备ID
     * @param list 属性值和上报值
     */
    void createAlertRecord(String did, List<DeviceAttributeAlertAdd> list);

    /**
     * 用bean的方式创建设备属性的告警信息<p/>
     * 上报的对象继承 BaseDeviceAlertData，field的名称就是属性名称，字段必须是BigDecimal
     * @param t 数据
     * @param <T> 类型
     */
    <T extends BaseDeviceAlertData> void createAlertRecord(T t);

    void handAlertRecord(int minCount);

    void deleteByDisable (DeleteRecordByDisableRequest params);
}
