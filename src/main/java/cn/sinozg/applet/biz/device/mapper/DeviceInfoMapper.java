package cn.sinozg.applet.biz.device.mapper;

import cn.sinozg.applet.biz.device.entity.DeviceInfo;
import cn.sinozg.applet.biz.device.vo.request.DeviceInfoPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceInfoPageResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 设备信息表 Mapper 接口
 * @author xieyubin
 * @since 2026-12-18 14:02:30
 */
public interface DeviceInfoMapper extends BaseMapper<DeviceInfo> {

    List<DeviceInfo> deviceIdTypeMapper ();

    /**
     * 根据条件分页查询设备信息表列表
     *
     * @param page 分页信息
     * @param params 设备信息表信息
     * @return 设备信息表信息集合信息
     */
    IPage<DeviceInfoPageResponse> pageInfo(Page<DeviceInfoPageResponse> page, @Param("p") DeviceInfoPageRequest params);
}
