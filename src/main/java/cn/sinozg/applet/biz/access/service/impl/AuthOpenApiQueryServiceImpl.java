package cn.sinozg.applet.biz.access.service.impl;

import cn.sinozg.applet.auth.model.AuthOpenApiCache;
import cn.sinozg.applet.auth.model.AuthOpenApiDetailInfo;
import cn.sinozg.applet.auth.service.AuthOpenApiQueryService;
import cn.sinozg.applet.biz.access.entity.OpenApiClient;
import cn.sinozg.applet.biz.access.service.OpenApiClientService;
import cn.sinozg.applet.biz.access.vo.request.OpenApiQueryRequest;
import jakarta.annotation.Resource;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author xieyubin
 * @since 2026-10-30 13:22:25
 */
@Service
public class AuthOpenApiQueryServiceImpl implements AuthOpenApiQueryService {

    @Resource
    private OpenApiClientService openApiClientService;

    @Override
    public AuthOpenApiDetailInfo queryDetail(String id, String appId, String appSecret) {
        OpenApiQueryRequest params = new OpenApiQueryRequest();
        params.setAppId(appId);
        params.setAppSecret(appSecret);
        params.setId(id);
        AuthOpenApiDetailInfo detail = openApiClientService.queryDetail(params);
        detail.setAuthUrl(List.of("/openApi/auth/**"));
        return detail;
    }

    @Override
    public void saveTokenInfo(String id, AuthOpenApiCache cache) {
        OpenApiClient client = new OpenApiClient();
        client.setId(id);
        client.setAccessToken(cache.getAccessToken());
        client.setRefreshToken(cache.getRefreshToken());
        client.setExpiresIn(cache.getExpiresIn());
        client.setRefreshExpiresIn(cache.getRefreshExpiresIn());
        openApiClientService.updateById(client);
    }
}
