package cn.sinozg.applet.biz.access.service.impl;

import cn.sinozg.applet.auth.model.AuthOpenApiDetailInfo;
import cn.sinozg.applet.biz.access.entity.OpenApiClient;
import cn.sinozg.applet.biz.access.mapper.OpenApiClientMapper;
import cn.sinozg.applet.biz.access.service.OpenApiClientService;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientCreateRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientPageRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiClientUpdateRequest;
import cn.sinozg.applet.biz.access.vo.request.OpenApiQueryRequest;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientInfoResponse;
import cn.sinozg.applet.biz.access.vo.response.OpenApiClientPageResponse;
import cn.sinozg.applet.common.core.base.BasePageResponse;
import cn.sinozg.applet.common.core.base.PagingRequest;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PageUtil;
import cn.sinozg.applet.common.utils.PojoUtil;
import cn.sinozg.applet.common.utils.StringUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import java.util.List;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;

/**
 * 授权客户端 服务实现类
 * @author xieyubin
 * @since 2026-10-30 13:20:27
 */
@Service
public class OpenApiClientServiceImpl extends ServiceImpl<OpenApiClientMapper, OpenApiClient> implements OpenApiClientService {

    @Resource
    private OpenApiClientMapper mapper;

    @Override
    public void createInfo(OpenApiClientCreateRequest params) {
        OpenApiClient entity = PojoUtil.copyBean(params, OpenApiClient.class);
        entity.setAppId(StringUtil.uuidNon());
        RandomStringUtils secure = RandomStringUtils.secure();
        entity.setAppSecret(secure.nextAlphanumeric(64));
        this.save(entity);
    }

    @Override
    public OpenApiClientInfoResponse getInfoById(String id) {
        OpenApiClient entity = this.infoById(id);
        return PojoUtil.copyBean(entity, OpenApiClientInfoResponse.class);
    }

    @Override
    public void deleteInfo(String id) {
        OpenApiClient dbInfo = this.infoById(id);
        this.removeById(dbInfo.getId());
    }

    @Override
    public void updateInfo(OpenApiClientUpdateRequest params) {
        this.infoById(params.getId());
        OpenApiClient entity = PojoUtil.copyBean(params, OpenApiClient.class);
        this.updateById(entity);
    }

    @Override
    public AuthOpenApiDetailInfo queryDetail(OpenApiQueryRequest params) {
        return mapper.queryDetail(params);
    }


    @Override
    public BasePageResponse<List<OpenApiClientPageResponse>> pageInfo(PagingRequest page, OpenApiClientPageRequest params) {
        PageUtil<OpenApiClientPageResponse, OpenApiClientPageRequest> pu = mapper::pageInfo;
        return pu.page(page, params);
    }

    /**
     * 查询详情
     * @param id 主键id
     * @return 实体对象
     */
    private OpenApiClient infoById(String id){
        OpenApiClient entity = this.getById(id);
        if (entity == null) {
            throw new AppException("未找到授权客户端！");
        }
        return entity;
    }
}
