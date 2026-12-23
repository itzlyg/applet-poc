/*
 * Copyright (C) 2020-2026, Xie YuBin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package cn.sinozg.applet.biz.td.service.impl;

import cn.sinozg.applet.biz.td.constant.TdContext;
import cn.sinozg.applet.biz.td.dto.MetersListRequest;
import cn.sinozg.applet.biz.td.entity.TsDeviceMeters;
import cn.sinozg.applet.biz.td.factory.TdTableCache;
import cn.sinozg.applet.biz.td.mapper.TsDeviceMetersMapper;
import cn.sinozg.applet.biz.td.model.TdInsertBatchParams;
import cn.sinozg.applet.biz.td.service.TsDeviceMetersService;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.utils.AppletUtil;
import cn.sinozg.applet.common.utils.BizUtil;
import cn.sinozg.applet.common.utils.PageUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 *
 * @author xieyubin
 * @since 2026-12-23 12:56:12
 */
@Slf4j
@Service
@DS(TdContext.DB_NAME)
public class TsDeviceMetersServiceImpl extends ServiceImpl<TsDeviceMetersMapper, TsDeviceMeters> implements TsDeviceMetersService {

    @Resource
    private TsDeviceMetersMapper tsDeviceMetersMapper;

    private static final String[] LOCATIONS = {"北京", "上海", "天津", "重庆", "沈阳",
            "南京", "武汉", "成都", "西安", "广州"};

    @Override
    public int insertBatch() {
        List<TsDeviceMeters> list = mockInsert();
        List<TdInsertBatchParams<TsDeviceMeters>> params = TdTableCache.batchParams(list,
                List.of(TsDeviceMeters::getGroupId, TsDeviceMeters::getLocation));
        return tsDeviceMetersMapper.insertSubBatch(params);
    }

    /**
     * 查询，这里 like 需要注意，在xml 里面不可以用CONCAT 拼接，使用bind 或者直接用MP实现
     * @param params 参数
     * @return 集合
     */
    @Override
    public List<TsDeviceMeters> metersList(MetersListRequest params) {
        if (AppletUtil.untieBoolean(params.getLambda())) {
            return this.list(new LambdaQueryWrapper<TsDeviceMeters>()
                    .eq(params.getGroupId() != null,  TsDeviceMeters::getGroupId, params.getGroupId())
                    .like(StringUtils.isNotBlank(params.getLocation()), TsDeviceMeters::getLocation, params.getLocation())
                    .orderByAsc(TsDeviceMeters::getTs));
        }
        return tsDeviceMetersMapper.metersList(params);
    }

    @Override
    public BasePageResponse<List<TsDeviceMeters>> pageInfo(PagingRequest page, MetersListRequest params) {
        PageUtil<TsDeviceMeters, MetersListRequest> pu = tsDeviceMetersMapper::metersPage;
        return pu.page(page, params);
    }

    private List<TsDeviceMeters> mockInsert(){
        List<TsDeviceMeters> list = new ArrayList<>();
        int total = BizUtil.endInt(5);
        for(int i = 0; i < total; i++){
            String st = String.format("t%04d", BizUtil.endInt(10000));
            list.addAll(mockInsert(st));
        }
        return list;
    }

    private List<TsDeviceMeters> mockInsert(String subTable){
        int total = BizUtil.endInt(20);
        TsDeviceMeters db = tsDeviceMetersMapper.subTableTags(subTable);
        String location;
        int groupId;
        if(db == null || StringUtils.isBlank(db.getLocation())){
            location = LOCATIONS[BizUtil.nextInt(LOCATIONS.length)];
            groupId = BizUtil.endInt(1000);
        } else {
            log.info("查询出来了数据。。");
            location = db.getLocation();
            groupId = db.getGroupId();
        }
        List<TsDeviceMeters> list = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            list.add(mockInsert(subTable, location, groupId));
        }
        return list;
    }

    private TsDeviceMeters mockInsert(String subTable, String location, int groupId){
        TsDeviceMeters e = new TsDeviceMeters();
        e.setSubTable(subTable);
        e.setLocation(location);
        e.setGroupId(groupId);

        e.setTs(LocalDateTime.now());
        e.setVoltage(BizUtil.nextInt(210, 230));
        e.setCurrent(BizUtil.nextFloat(10, 20));
        e.setPhase(BizUtil.nextFloat(0, 1));
        AppletUtil.sleep(BizUtil.nextInt(1, 50));
        return e;
    }
}
