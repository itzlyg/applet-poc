package cn.sinozg.applet.biz.device.service.impl;

import cn.sinozg.applet.biz.device.entity.DeviceAlert;
import cn.sinozg.applet.biz.device.entity.DeviceAlertRecord;
import cn.sinozg.applet.biz.device.enums.AlarmType;
import cn.sinozg.applet.biz.device.factory.AttributesConfigFactory;
import cn.sinozg.applet.biz.device.mapper.DeviceAlertRecordMapper;
import cn.sinozg.applet.biz.device.service.DeviceAlertRecordService;
import cn.sinozg.applet.biz.device.service.DeviceAlertService;
import cn.sinozg.applet.biz.device.vo.model.AlertAttributeConfig;
import cn.sinozg.applet.biz.device.vo.model.AlertDeleteInfo;
import cn.sinozg.applet.biz.device.vo.model.BaseDeviceAlertData;
import cn.sinozg.applet.biz.device.vo.model.DeviceAttributeAlert;
import cn.sinozg.applet.biz.device.vo.model.DeviceAttributeAlertAdd;
import cn.sinozg.applet.biz.device.vo.model.HandAlertRecordCollector;
import cn.sinozg.applet.biz.device.vo.model.RecordStatusCache;
import cn.sinozg.applet.biz.device.vo.request.DeleteRecordByDisableRequest;
import cn.sinozg.applet.biz.device.vo.request.DeviceAlertDeleteRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAlertRecordRankResponse;
import cn.sinozg.applet.common.constant.Constants;
import cn.sinozg.applet.common.constant.RedisKey;
import cn.sinozg.applet.common.utils.AppletUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import cn.sinozg.applet.common.utils.RedisUtil;
import cn.sinozg.applet.common.utils.SnowFlake;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 设备属性告警流水 服务实现类
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
@Service
public class DeviceAlertRecordServiceImpl extends ServiceImpl<DeviceAlertRecordMapper, DeviceAlertRecord> implements DeviceAlertRecordService {

    @Resource
    private DeviceAlertRecordMapper mapper;

    @Resource
    private DeviceAlertService deviceAlertService;

    private static final Map<Class<?>, Map<String, Function<?, BigDecimal>>> ATTR_ENTITY_MAP = HashMap.newHashMap(16);

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createAlertRecord(String did, String attributeValue, BigDecimal curValue) {
        this.createAlertRecord(did, List.of(new DeviceAttributeAlertAdd(attributeValue, curValue)));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createAlertRecord(String did, List<DeviceAttributeAlertAdd> list) {
        Map<String, AlertAttributeConfig> attrConfig = AttributesConfigFactory.deviceConfigMap(did);
        if (attrConfig == null) {
            return;
        }
        List<DeviceAlertRecord> records = new ArrayList<>();
        AlertAttributeConfig config;
        String av;
        for (DeviceAttributeAlertAdd add : list) {
            av = add.getAttributeValue();
            config = attrConfig.get(av);
            if (config == null || add.getCurValue() == null || (config.getAlertThreshold() == null && config.getWarningThreshold() == null)) {
                continue;
            }
            AlarmType type = alarmType(config, add.getCurValue());
            if (type == AlarmType.ALARM_WARNING) {
                String batchNo = SnowFlake.genId();
                records.add(addRecord(did, av, AlarmType.WARNING, add.getCurValue(), config.getWarningThreshold(), batchNo));
                records.add(addRecord(did, av, AlarmType.ALERT, add.getCurValue(), config.getAlertThreshold(), batchNo));
            } else {
                BigDecimal threshold = null;
                if (type == AlarmType.ALERT) {
                    threshold = config.getAlertThreshold();
                } else if (type == AlarmType.WARNING) {
                    threshold = config.getWarningThreshold();
                }
                records.add(addRecord(did, av, type, add.getCurValue(), threshold));
            }
        }
        if (CollectionUtils.isNotEmpty(records)) {
            for (DeviceAlertRecord r : records) {
                buildRecord(r);
                mapper.insert(r);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public <T extends BaseDeviceAlertData> void createAlertRecord(T t) {
        List<DeviceAttributeAlertAdd> addList = recordAttr(t);
        if (CollectionUtils.isNotEmpty(addList)) {
            this.createAlertRecord(t.getDeviceId(), addList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void handAlertRecord(int minCount) {
        List<DeviceAlertRecordRankResponse> list = mapper.recordRank(minCount);
        HandAlertRecordCollector collector = collector(list);
        if (collector == null) {
            return;
        }
        // 1、删除 流水和记录
        if (CollectionUtils.isNotEmpty(collector.getDelList())) {
            List<DeviceAlertDeleteRequest> deletes = new ArrayList<>();
            List<DeviceAlertDeleteRequest> deleteRecords = new ArrayList<>();
            for (AlertDeleteInfo del : collector.getDelList()) {
                deleteRecords.add(new DeviceAlertDeleteRequest(del.getDeviceId(), del.getAttributeValue(), del.getEndTime()));
                if (del.getEndTime() == null) {
                    deletes.add(new DeviceAlertDeleteRequest(del.getDeviceId(), del.getAttributeValue()));
                }
            }
            if (CollectionUtils.isNotEmpty(deleteRecords)) {
                mapper.deleteAlertBatch(deleteRecords);
            }
            if (CollectionUtils.isNotEmpty(deletes)) {
                deletes.sort(Comparator.comparing(DeviceAlertDeleteRequest::getDeviceId));
                deviceAlertService.deleteAlertBatch(deletes);
                deleteAlertCache(deletes);
            }
        }
        // 2、更新新增的数据，或者update的数据 先删除再新增
        if (CollectionUtils.isNotEmpty(collector.getAddList())) {
            List<DeviceAlert> alerts = new ArrayList<>();
            List<DeviceAlertDeleteRequest> deletes = new ArrayList<>();
            // 处理完成的
            List<String> processedRecord = new ArrayList<>();
            for (DeviceAttributeAlert alert : collector.getAddList()) {
                deletes.add(new DeviceAlertDeleteRequest(alert.getDeviceId(), alert.getAttributeValue()));
                if (alert.getType() != AlarmType.NORMAL) {
                    alerts.add(alert(alert));
                }
                processedRecord.add(alert.getRankId());
            }
            if (CollectionUtils.isNotEmpty(deletes)) {
                deviceAlertService.deleteAlertBatch(deletes);
            }
            if (CollectionUtils.isNotEmpty(alerts)) {
                deviceAlertService.saveBatch(alerts);
            }
            if (CollectionUtils.isNotEmpty(processedRecord)) {
                this.update(new LambdaUpdateWrapper<DeviceAlertRecord>().set(DeviceAlertRecord::isProcessed, true)
                        .in(DeviceAlertRecord::getId, processedRecord));
            }
        }
    }

    @Override
    public void deleteByDisable (DeleteRecordByDisableRequest params){
        mapper.deleteByDeviceType(params);
        deviceAlertService.deleteByDeviceType(params);
    }

    /**
     * 将记录转为属性
     * @param t 对象
     * @return 属性信息
     * @param <T> 类型
     */
    private <T extends BaseDeviceAlertData> List<DeviceAttributeAlertAdd> recordAttr(T t) {
        Map<String, Function<?, BigDecimal>> attrMap = ATTR_ENTITY_MAP.get(t.getClass());
        if (attrMap == null) {
            List<Field> fields = PojoUtil.allField(t.getClass());
            attrMap = HashMap.newHashMap(16);
            for (Field field : fields) {
                if (field.getType() == BigDecimal.class) {
                    attrMap.put(field.getName(), PojoUtil.getSet(field, true).getKey());
                }
            }
            ATTR_ENTITY_MAP.put(t.getClass(), attrMap);
        }
        List<DeviceAttributeAlertAdd> list = new ArrayList<>();
        Function<T, BigDecimal> fun;
        for (Map.Entry<String, Function<?, BigDecimal>> e : attrMap.entrySet()) {
            fun = PojoUtil.cast(e.getValue());
            if (fun != null) {
                list.add(new DeviceAttributeAlertAdd(e.getKey(), fun.apply(t)));
            }
        }
        return list;
    }

    /**
     * 收集处理数据
     * @param list 数据源
     * @return 处理后的数据
     */
    private HandAlertRecordCollector collector (List<DeviceAlertRecordRankResponse> list){
        HandAlertRecordCollector collector = null;
        if (CollectionUtils.isNotEmpty(list)) {
            collector = new HandAlertRecordCollector();
            Map<String, List<DeviceAlertRecordRankResponse>> deviceAlertMap = PojoUtil.groupMap(list, DeviceAlertRecordRankResponse::getDeviceId);
            String did;
            String attributeValue;
            for (Map.Entry<String, List<DeviceAlertRecordRankResponse>> e : deviceAlertMap.entrySet()) {
                did = e.getKey();
                Map<String, AlertAttributeConfig> attrConfig = AttributesConfigFactory.deviceConfigMap(did);
                if (attrConfig == null) {
                    collector.del(new AlertDeleteInfo(did));
                    continue;
                }
                Map<String, List<DeviceAlertRecordRankResponse>> attrMap = PojoUtil.groupMap(e.getValue(), DeviceAlertRecordRankResponse::getAttributeValue);
                for (Map.Entry<String, List<DeviceAlertRecordRankResponse>> ae : attrMap.entrySet()) {
                    attributeValue = ae.getKey();
                    if (!attrConfig.containsKey(attributeValue)) {
                        collector.del(new AlertDeleteInfo(did, attributeValue));
                        continue;
                    }
                    DeviceAttributeAlert attributeAlert = deviceAttributeStatus(ae.getValue(), attrConfig.get(attributeValue));
                    if (attributeAlert == null) {
                        continue;
                    }
                    collector.add(attributeAlert);
                    collector.del(new AlertDeleteInfo(did, attributeValue, attributeAlert.getCurTime()));
                }
            }

        }
        return collector;
    }


    /**
     * 获取一个设备的属性的状态，为null则 不变
     * 1、同时有预警和告警的 用倒叙处理为告警
     * 2、正常的最先处理
     * 3、再判断此时的记录是否已经被处理，被处理的直接忽略整条记录
     * @param ranks 记录数
     * @param config 配置
     * @return 状态
     */
    private DeviceAttributeAlert deviceAttributeStatus(List<DeviceAlertRecordRankResponse> ranks, AlertAttributeConfig config) {
        ranks.sort(Comparator.comparing(DeviceAlertRecordRankResponse::getCurTime).reversed()
                .thenComparing(Comparator.comparing(DeviceAlertRecordRankResponse::getAlarmType).reversed()));
        List<AlarmType> types = List.of(AlarmType.NORMAL, AlarmType.ALERT, AlarmType.WARNING);
        for (DeviceAlertRecordRankResponse rank : ranks) {
            for (AlarmType type : types) {
                if (compareCount(type, rank, config)) {
                    return rank.isProcessed() ? null : new DeviceAttributeAlert(type, rank);
                }
            }
        }
        return null;
    }

    /**
     * 比较 是否超过设置的值
     * @param type 类型
     * @param rank 记录
     * @param config 配置
     * @return 是否超过
     */
    private boolean compareCount(AlarmType type, DeviceAlertRecordRankResponse rank, AlertAttributeConfig config) {
        if (!Strings.CS.equals(rank.getAlarmType(), type.getCode())) {
            return false;
        }
        Integer configCount = type == AlarmType.NORMAL ? config.getRecoveryCount() : config.getConsecutiveCount();
        // 不设置就不考虑
        if (configCount == null) {
            return false;
        }
        if (rank.getRepeatGroupCount() >= configCount) {
            return true;
        }
        // 如果不满足 判断时间
        return config.getWindowTime() != null && System.currentTimeMillis() - rank.getFirstTime() >= config.getWindowTime();
    }

    private DeviceAlertRecord addRecord (String did, String attributeValue, AlarmType type, BigDecimal cv, BigDecimal tv){
        return addRecord(did, attributeValue, type, cv, tv, null);
    }

    private DeviceAlertRecord addRecord (String did, String attributeValue, AlarmType type, BigDecimal cv, BigDecimal tv, String batchNo){
        String groupKey = String.format("%s_%s_%s", did, attributeValue, type.getCode());
        DeviceAlertRecord dar = new DeviceAlertRecord();
        dar.setId(SnowFlake.genId());
        dar.setDeviceId(did);
        dar.setAttributeValue(attributeValue);
        dar.setAlarmType(type.getCode());
        dar.setGroupKey(groupKey);

        dar.setCurValue(cv);
        dar.setThresholdValue(tv);
        dar.setCurTime(LocalDateTime.now());
        dar.setBatchNo(batchNo);
        return dar;
    }

    /**
     * 告警对象
     * @param alert 信息
     * @return 告警信息
     */
    private DeviceAlert alert(DeviceAttributeAlert alert){
        DeviceAlert a = new DeviceAlert();
        a.setDeviceId(alert.getDeviceId());
        a.setAttributeValue(alert.getAttributeValue());
        a.setAlarmType(alert.getType().getCode());
        a.setCurValue(alert.getCurValue());
        a.setThresholdValue(alert.getThresholdValue());
        a.setAlertTime(alert.getCurTime());
        return a;
    }

    /**
     * 获取告警类型
     * @param config 配置
     * @param value 值
     * @return  告警类型
     */
    private AlarmType alarmType (AlertAttributeConfig config, BigDecimal value){
        BigDecimal threshold = config.getAlertThreshold();
        if (threshold != null && config.getWarningThreshold() != null) {
            if (value.compareTo(threshold) >= 0) {
                return AlarmType.ALARM_WARNING;
            }
            if (value.compareTo(config.getWarningThreshold()) >= 0) {
                return AlarmType.WARNING;
            }
        } else {
            if (threshold != null && value.compareTo(threshold) >= 0) {
                return AlarmType.ALERT;
            }
            if (config.getWarningThreshold() != null && value.compareTo(config.getWarningThreshold()) >= 0) {
                return AlarmType.WARNING;
            }
        }
        return AlarmType.NORMAL;
    }

    /**
     * 更新最新的 计数和第一次的上报时间
     * @param adr 记录
     */
    private void buildRecord (DeviceAlertRecord adr){
        String key = cacheKey(adr.getDeviceId(), adr.getAttributeValue());
        Map<String, RecordStatusCache> cache = RedisUtil.getCacheObject(key);
        if (cache == null) {
            cache = cacheByDb(adr);
        }
        // 1、正常
        int count = 1;
        String alarmType = adr.getAlarmType();
        long firstTime = System.currentTimeMillis();
        RecordStatusCache cc = null;
        if (cache != null) {
            Pair<Boolean, RecordStatusCache> pair = shouldAdd(cache, alarmType, adr.getBatchNo());
            cc = pair.getValue();
            if (AppletUtil.untieBoolean(pair.getKey())) {
                count += cc.getCount();
                firstTime = cc.getFirstTime();
            }
        } else {
            cache = HashMap.newHashMap(16);
        }
        if (cc == null) {
            cc = new RecordStatusCache();
            cc.setAlertType(adr.getAlarmType());
            cc.setIndex(0);
        }
        cc.setFirstTime(firstTime);
        cc.setCount(count);
        cc.setBatchNo(adr.getBatchNo());
        adr.setFirstTime(firstTime);
        adr.setRepeatGroupCount(count);
        cache.put(alarmType, cc);
        sort(cache, alarmType);
        RedisUtil.setCacheObject(key, cache, Duration.ofMinutes(10));
    }

    /**
     * 从数据库获取
     * @param adr 最新的记录
     * @return 数据
     */
    private Map<String, RecordStatusCache> cacheByDb (DeviceAlertRecord adr){
        List<RecordStatusCache> caches = mapper.ranksCache(adr);
        Map<String, RecordStatusCache> cache = null;
        if (CollectionUtils.isNotEmpty(caches)) {
            cache = HashMap.newHashMap(16);
            RecordStatusCache c;
            for (int i = 0, j = caches.size(); i < j; i++) {
                c = caches.get(i);
                c.setIndex(i);
                cache.put(c.getAlertType(), c);
            }
        }
        return cache;
    }

    /**
     * 删除 告警缓存
     * @param deletes 信息
     */
    private void deleteAlertCache (List<DeviceAlertDeleteRequest> deletes){
        for (DeviceAlertDeleteRequest delete : deletes) {
            if (StringUtils.isNotBlank(delete.getAttributeValue())) {
                RedisUtil.deleteObject(cacheKey(delete.getDeviceId(), delete.getAttributeValue()));
            } else {
                RedisUtil.deleteKeys(cacheKey(delete.getDeviceId(), Constants.ALL));
            }
        }
    }

    private String cacheKey (String did, String attValue){
        return String.format(RedisKey.ALERT_RANK, did, attValue);
    }

    /**
     * 判断当前记录是否是新的类型
     * @param cache 缓存
     * @param ct 类型
     * @param batchNo 批次号
     * @return 是否新增
     */
    private Pair<Boolean, RecordStatusCache> shouldAdd (Map<String, RecordStatusCache> cache, String ct, String batchNo){
        RecordStatusCache cc = cache.get(ct);
        boolean shouldAdd = false;
        if (cc != null) {
            if (cc.getIndex() == 0) {
                shouldAdd = true;
            } else if (AlarmType.WARNING.getCode().equals(ct)) {
                RecordStatusCache ac = cache.get(AlarmType.ALERT.getCode());
                shouldAdd = ac != null && ac.getIndex() == 1;
            } else if (AlarmType.ALERT.getCode().equals(ct)) {
                RecordStatusCache wc = cache.get(AlarmType.WARNING.getCode());
                shouldAdd = wc != null && wc.getIndex() == 1 && StringUtils.isNotBlank(batchNo) && Strings.CS.equals(batchNo, wc.getBatchNo());
            }
        }
        return Pair.of(shouldAdd, cc);
    }

    /**
     * redis 里面的排序
     * @param cache 缓存
     * @param ct 当前key
     */
    private void sort (Map<String, RecordStatusCache> cache, String ct) {
        List<RecordStatusCache> otherCache = new ArrayList<>();
        for (Map.Entry<String, RecordStatusCache> e : cache.entrySet()) {
            if (!e.getKey().equals(ct)) {
                otherCache.add(e.getValue());
            }
        }
        if (CollectionUtils.isNotEmpty(otherCache)) {
            RecordStatusCache temp;
            otherCache.sort(Comparator.comparing(RecordStatusCache::getIndex));
            for (int i = 0, j = otherCache.size(); i < j; i++) {
                temp = otherCache.get(i);
                temp.setIndex(i + 1);
                cache.put(temp.getAlertType(), temp);
            }
        }
    }
}
