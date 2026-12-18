package cn.sinozg.applet.biz.device.mapper;

import cn.sinozg.applet.biz.device.entity.DeviceAttributes;
import cn.sinozg.applet.biz.device.vo.model.AlertAttributeConfig;
import cn.sinozg.applet.biz.device.vo.request.DeviceAttributesPageRequest;
import cn.sinozg.applet.biz.device.vo.response.DeviceAttributesPageResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 设备属性定义 Mapper 接口
 * @author xieyubin
 * @since 2026-12-18 14:02:29
 */
public interface DeviceAttributesMapper extends BaseMapper<DeviceAttributes> {

    List<AlertAttributeConfig> attributeConfig ();

    /**
     * 根据条件分页查询设备属性定义列表
     *
     * @param page 分页信息
     * @param params 设备属性定义信息
     * @return 设备属性定义信息集合信息
     */
    IPage<DeviceAttributesPageResponse> pageInfo(Page<DeviceAttributesPageResponse> page, @Param("p") DeviceAttributesPageRequest params);
}
