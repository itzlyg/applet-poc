package cn.sinozg.applet.biz.access.mapper;

import cn.sinozg.applet.biz.access.entity.UserMfaInfo;
import cn.sinozg.applet.biz.access.vo.request.UserMfaByUidRequest;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户授权信息 Mapper 接口
 * @author xieyubin
 * @since 2026-11-10 22:44:49
 */
public interface UserMfaInfoMapper extends BaseMapper<UserMfaInfo> {

    UserMfaInfo userMfaByUid(@Param("p") UserMfaByUidRequest params);
}
