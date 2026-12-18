package cn.sinozg.applet.biz.explore.service.impl;

import cn.sinozg.applet.biz.explore.entity.PushLog;
import cn.sinozg.applet.biz.explore.mapper.PushLogMapper;
import cn.sinozg.applet.biz.explore.service.PushLogService;
import cn.sinozg.applet.biz.explore.vo.request.PushLogCreateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushLogQueryRequest;
import cn.sinozg.applet.biz.explore.vo.response.PushLogListResponse;
import cn.sinozg.applet.biz.monthly.handler.MonthlyTableHandler;
import cn.sinozg.applet.biz.monthly.service.MonthlyTableService;
import cn.sinozg.applet.biz.monthly.util.MonthlyTableUtil;
import cn.sinozg.applet.common.annotation.MonthlyTable;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.DateUtil;
import cn.sinozg.applet.common.utils.PageUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 推送日志 服务实现类<br/>
 * 演示按月创建表、写表的用法
 * @author xieyubin
 * @since 2026-12-18 16:07:26
 */
@Service
public class PushLogServiceImpl extends ServiceImpl<PushLogMapper, PushLog> implements PushLogService {

    @Resource
    private PushLogMapper mapper;

    @Resource
    private MonthlyTableService monthlyTableService;

    /**
     * 自动切换
     * @param params can素
     */
    @Override
    @MonthlyTable
    public void saveLog(PushLogCreateRequest params) {
        PushLog sl = PojoUtil.copyBean(params, PushLog.class);
        this.save(sl);
    }

    /**
     * 在代码里面实现切换
     * @param params 参数
     * @return 日期
     */
    @Override
    public List<PushLogListResponse> queryList(PushLogQueryRequest params) {
        int offset = MonthlyTableUtil.offsetMonth(YearMonth.from(DateUtil.parseDate(params.getDateTime())));
        // 判断表是否存在，这里可以不处理，框架会自动处理，这里是为了说明有这个方法
        boolean exists = offset == 0 || monthlyTableService.existsTable("t_push_log", offset);
        if (!exists) {
            return new ArrayList<>();
        }
        // 切换表
        MonthlyTableHandler.select(offset);
        return mapper.listInfo(params);
    }

    /**
     * 分页查询 通过spEL 设置 月度
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    @Override
    @MonthlyTable(date = "#params.dateTime")
    public BasePageResponse<List<PushLogListResponse>> pageInfo(PagingRequest page, PushLogQueryRequest params) {
        PageUtil<PushLogListResponse, PushLogQueryRequest> pu = mapper::pageInfo;
        return pu.page(page, params);
    }

    /**
     * 查询详情
     * @param id 主键id
     * @return 实体对象
     */
    private PushLog infoById(String id){
        PushLog entity = this.getById(id);
        if (entity == null) {
            throw new AppException("未找到推送日志！");
        }
        return entity;
    }
}
