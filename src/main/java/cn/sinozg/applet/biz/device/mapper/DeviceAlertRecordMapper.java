package cn.sinozg.applet.biz.device.mapper;

import cn.sinozg.applet.biz.device.entity.DeviceAlertRecord;
import cn.sinozg.applet.biz.device.vo.model.RecordStatusCache;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertDeleteRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertRecordRankResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 设备属性告警流水 Mapper 接口
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
public interface DeviceAlertRecordMapper extends BaseMapper<DeviceAlertRecord> {

    void createDeviceAlertRecord(@Param("p") DeviceAlertRecord deviceAlertRecord);

    List<DeviceAlertRecordRankResponse> recordRank(int minCount);

    List<RecordStatusCache> ranksCache (@Param("p") DeviceAlertRecord params);

    long deleteAlertBatch(@Param("list") List<DeviceAlertDeleteRequest> alerts);

    void deleteByDeviceType(@Param("p") DeleteRecordByDisableRequest params);
}
