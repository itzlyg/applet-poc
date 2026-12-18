package cn.sinozg.applet.biz.access.service;

import cn.sinozg.applet.auth.model.AuthOpenApiDetailInfo;
import cn.sinozg.applet.biz.access.entity.OpenApiClient;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientCreateRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientPageRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientUpdateRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiQueryRequest;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientInfoResponse;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import com.baomidou.mybatisplus.spring.service.IService;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 授权客户端 服务类
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
public interface OpenApiClientService extends IService<OpenApiClient> {
    /**
     * 新增授权客户端
     * @param params 授权客户端
     */
    void createInfo (OpenApiClientCreateRequest params);

    /**
     * 查询详情
     * @param id 主键
     * @return 对象
     */
    OpenApiClientInfoResponse getInfoById(String id);
    /**
     * 根据主键删除数据
     * @param id 主键
     */
    void deleteInfo(String id);
    /**
    * 修改授权客户端
    * @param params 授权客户端
    */
    void updateInfo(OpenApiClientUpdateRequest params);

    AuthOpenApiDetailInfo queryDetail(@Param("p") OpenApiQueryRequest params);
    /**
     * 分页查询
     * @param page 分页对象
     * @param params 参数
     * @return 分页集合
     */
    BasePageResponse<List<OpenApiClientPageResponse>> pageInfo(PagingRequest page, OpenApiClientPageRequest params);
}
