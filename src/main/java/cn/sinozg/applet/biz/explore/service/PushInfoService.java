package cn.sinozg.applet.biz.explore.service;

import cn.sinozg.applet.biz.explore.entity.PushInfo;
import cn.sinozg.applet.biz.explore.vo.request.PushInfoCreateRequest;
import cn.sinozg.applet.biz.explore.vo.request.PushInfoUpdateRequest;
import com.baomidou.mybatisplus.spring.service.IService;

/**
 * 推送信息 服务类
 * @author xieyubin
 * @since 2026-12-18 17:17:59
 */
public interface PushInfoService extends IService<PushInfo> {

    /**
     * 新增推送信息
     * @param params 推送信息
     */
    void createInfo (PushInfoCreateRequest params);
    /**
     * 根据主键删除数据
     * @param id 主键
     */
    void deleteInfo(String id);
    /**
     * 修改推送信息
     * @param params 推送信息
     */
    void updateInfo(PushInfoUpdateRequest params);
}
