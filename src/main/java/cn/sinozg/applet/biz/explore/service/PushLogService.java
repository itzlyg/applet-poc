package cn.sinozg.applet.biz.explore.service;

import cn.sinozg.applet.biz.explore.entity.PushLog;
import cn.sinozg.applet.biz.explore.vo.request.PushLogCreateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushLogQueryRequest;
import cn.sinozg.applet.biz.explore.vo.response.PushLogListResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.util.List;

/**
 * 推送日志 服务类
 * @author xieyubin
 * @since 2026-12-18 16:07:26
 */
public interface PushLogService extends IService<PushLog> {

    void saveLog(PushLogCreateRequest pushLog);

    List<PushLogListResponse> queryList(PushLogQueryRequest params);

    /**
     * 分页查询 通过spEL 设置
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    BasePageResponse<List<PushLogListResponse>> pageInfo(PagingRequest page, PushLogQueryRequest params);
}
