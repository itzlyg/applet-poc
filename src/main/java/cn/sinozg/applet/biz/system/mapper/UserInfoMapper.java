package cn.sinozg.applet.biz.system.mapper;

import cn.sinozg.applet.biz.system.entity.UserInfo;
import cn.sinozg.applet.biz.system.vo.request.PasswordLoginRequest;
import cn.sinozg.applet.biz.system.vo.response.LoginUserQueryResponse;
import cn.sinozg.applet.common.core.model.LoginUserVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户信息表 Mapper 接口
 * @author xieyubin
 * @since 2023-03-24 14:52:38
 */
public interface UserInfoMapper extends BaseMapper<UserInfo> {

    /**
     *
     * @param id id
     * @return 用户
     */
    LoginUserVo userInfo(String id);

    /**
     * 查询登陆信息
     * @param params 用户信息
     * @return 用户
     */
    LoginUserQueryResponse loginUserInfoByPwd(@Param("p") PasswordLoginRequest params);
}
