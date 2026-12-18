package cn.sinozg.applet.biz.explore.mapper;

import cn.sinozg.applet.biz.explore.entity.PushLog;
import cn.sinozg.applet.biz.explore.vo.request.PushLogQueryRequest;
import cn.sinozg.applet.biz.explore.vo.response.PushLogListResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 推送日志 Mapper 接口
 * @author xieyubin
 * @since 2026-12-18 16:07:26
 */
public interface PushLogMapper extends BaseMapper<PushLog> {

    List<PushLogListResponse> listInfo(@Param("p") PushLogQueryRequest params);
    /**
     * 根据条件分页查询推送日志列表
     *
     * @param page 分页信息
     * @param params 推送日志信息
     * @return 推送日志信息集合信息
     */
    IPage<PushLogListResponse> pageInfo(Page<PushLogListResponse> page, @Param("p") PushLogQueryRequest params);
}
