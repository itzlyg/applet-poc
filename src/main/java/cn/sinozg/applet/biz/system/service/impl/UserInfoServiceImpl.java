package cn.sinozg.applet.biz.system.service.impl;

import cn.sinozg.applet.biz.system.entity.UserInfo;
import cn.sinozg.applet.biz.system.mapper.UserInfoMapper;
import cn.sinozg.applet.biz.system.service.UserInfoService;
import cn.sinozg.applet.biz.system.vo.request.PasswordLoginRequest;
import cn.sinozg.applet.biz.system.vo.response.LoginUserQueryResponse;
import cn.sinozg.applet.common.core.model.LoginUserVo;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.service.CipherService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 用户信息表 服务实现类
 * @author xieyubin
 * @since 2023-03-24 14:52:38
 */
@Slf4j
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserInfoService {

    @Resource
    private UserInfoMapper mapper;

    @Resource
    private CipherService cipherService;

    @Override
    public LoginUserVo userInfo(String id) {
        LoginUserVo user = mapper.userInfo(id);
        if (user == null) {
            throw new AppException("用户信息不存在！");
        }
        return user;
    }

    @Override
    public LoginUserQueryResponse loginUserInfoByPwd(PasswordLoginRequest params) {
        return mapper.loginUserInfoByPwd(params);
    }
}
