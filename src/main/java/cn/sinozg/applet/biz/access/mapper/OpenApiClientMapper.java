package cn.sinozg.applet.biz.access.mapper;

import cn.sinozg.applet.auth.model.AuthOpenApiDetailInfo;
import cn.sinozg.applet.biz.access.entity.OpenApiClient;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientPageRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiQueryRequest;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientPageResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
 * 授权客户端 Mapper 接口
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
public interface OpenApiClientMapper extends BaseMapper<OpenApiClient> {

    AuthOpenApiDetailInfo queryDetail(@Param("p") OpenApiQueryRequest params);
    /**
     * 根据条件分页查询授权客户端列表
     *
     * @param page 分页信息
     * @param params 授权客户端信息
     * @return 授权客户端信息集合信息
     */
    IPage<OpenApiClientPageResponse> pageInfo(Page<OpenApiClientPageResponse> page, @Param("p") OpenApiClientPageRequest params);
}
