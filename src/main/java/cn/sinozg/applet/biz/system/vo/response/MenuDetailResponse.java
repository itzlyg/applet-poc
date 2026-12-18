package cn.sinozg.applet.biz.system.vo.response;

import cn.sinozg.applet.common.annotation.DictTrans;
import cn.sinozg.applet.common.enums.DictType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 菜单详情
 * @author xieyubin
 * @since 2023-04-12 21:54:55
 */
@Data
public class MenuDetailResponse {

    /** 主键 */
    @Schema(description = "主键")
    private String id;


    /** 菜单编码 */
    @Schema(description = "菜单编码")
    private String menuCode;

    /** 顺序号 */
    @Schema(description = "顺序号")
    private Integer seqNo;

    /** 菜单名称 */
    @Schema(description = "菜单名称")
    private String menuName;

    /** 菜单地址 */
    @Schema(description = "菜单地址")
    private String menuUrl;

    @Schema(description = "图标类型;01:el 02:svg")
    @DictTrans(type = DictType.ICON_TYPE)
    private String iconType;

    /** 菜单图标 */
    @Schema(description = "菜单图标")
    private String menuIcon;


    /** 菜单类型;01 菜单 02按钮 */
    @Schema(description = "菜单类型;01 菜单 02按钮")
    private String menuType;


    /** 渠道 01:web 02:手机 */
    @Schema(description = "渠道 01:web 02:手机")
    private String channel;

    @Schema(description = "备注")
    private String remark;
}