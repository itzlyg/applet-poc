package cn.sinozg.applet.biz.system.vo.response;

import cn.sinozg.applet.common.annotation.DictTrans;
import cn.sinozg.applet.common.annotation.PicUrl;
import cn.sinozg.applet.common.enums.DictType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author xieyubin
 * @since 2024-05-14 22:35:11
 */
@Data
public class UserInfoPageResponse {

    /** 用户ID */
    @Schema(description = "用户ID")
    private String id;

    /** 头像 */
    @PicUrl
    @Schema(description = "头像")
    private String avatar;

    /** 用户账号 */
    @Schema(description = "用户账号")
    private String userName;

    /** 用户昵称 */
    @Schema(description = "用户昵称")
    private String nickName;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    private String email;

    /** 手机号码 */
    @Schema(description = "手机号码")
    private String phoneNum;

    /** 用户性别 */
    @DictTrans(type = DictType.GENDER)
    @Schema(description = "用户性别")
    private String sex;

    /** 帐号状态 */
    @DictTrans(type = DictType.DATA_STATUS)
    @Schema(description = "帐号状态;00正常 01停用")
    private String dataStatus;

    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    @Schema(description = "最后登录时间")
    private LocalDateTime loginTime;
}
