package cn.sinozg.applet.biz.system.service;

import cn.sinozg.applet.biz.system.entity.UserInfo;
import cn.sinozg.applet.biz.system.vo.request.PasswordLoginRequest;
import cn.sinozg.applet.biz.system.vo.response.LoginUserQueryResponse;
import cn.sinozg.applet.common.core.model.LoginUserVo;
import com.baomidou.mybatisplus.spring.service.IService;

/**
 * 用户信息表 服务类
 * @author xieyubin
 * @since 2023-03-24 14:52:38
 */
public interface UserInfoService extends IService<UserInfo> {

    LoginUserVo userInfo(String id);

    LoginUserQueryResponse loginUserInfoByPwd(PasswordLoginRequest params);
}
