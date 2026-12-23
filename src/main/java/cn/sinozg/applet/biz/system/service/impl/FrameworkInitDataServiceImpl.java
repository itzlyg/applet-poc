package cn.sinozg.applet.biz.system.service.impl;

import cn.sinozg.applet.biz.kafka.scheduled.DelayMsgTransferTask;
import cn.sinozg.applet.biz.system.service.DictDataService;
import cn.sinozg.applet.common.core.model.DictDataVo;
import cn.sinozg.applet.common.service.FrameworkInitDataService;
import cn.sinozg.applet.common.utils.ConfigUtil;
import cn.sinozg.applet.common.utils.DictUtil;
import cn.sinozg.applet.common.utils.ThreadPool;
import com.baomidou.mybatisplus.annotation.DbType;
import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 需要启动后加载到系统缓存的方法
 * @author xieyubin
 * @since 2023-03-24 13:13:59
 */
@Slf4j
@Service
public class FrameworkInitDataServiceImpl implements FrameworkInitDataService {

    @Resource
    private DictDataService dictDataService;

    /**
     * 需要初始化到缓存的接口实现
     *  还会定时刷新
     */
    @Override
    public void cacheSystemData() {
        Map<String, List<DictDataVo>> data = HashMap.newHashMap(1024);
        Map<String, List<DictDataVo>> dictDataMap = dictDataService.allDictCache();
        data.putAll(dictDataMap);
        log.info("加载客户的数据字典信息！！");
        DictUtil.setDictCache(data);
        log.info("缓存标准数据成功！");
    }

    @Override
    public void initSystemInfo() {
        ConfigUtil.setDbType(DbType.MYSQL);
        ThreadPool.execute(new DelayMsgTransferTask());
    }
}