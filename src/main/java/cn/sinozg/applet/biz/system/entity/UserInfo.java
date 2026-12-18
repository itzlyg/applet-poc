package cn.sinozg.applet.biz.system.entity;

import cn.sinozg.applet.common.core.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 用户表信息
 * @author xieyubin
 * @since 2025-10-22 22:02:11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user_info")
@Schema(name = "UserInfo", description = "用户表信息")
public class UserInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 账号 */
    @Schema(description = "账号")
    @TableField("user_name")
    private String userName;

    /** 昵称 */
    @Schema(description = "昵称")
    @TableField("nick_name")
    private String nickName;

    /** 密码 */
    @Schema(description = "密码")
    @TableField("password")
    private String password;

    /** 手机号 */
    @Schema(description = "手机号")
    @TableField("phone_num")
    private String phoneNum;

    /** 用户邮箱 */
    @Schema(description = "用户邮箱")
    @TableField("email")
    private String email;

    /** 用户性别 */
    @Schema(description = "用户性别")
    @TableField("sex")
    private String sex;

    /** 头像地址 */
    @Schema(description = "头像地址")
    @TableField("avatar")
    private String avatar;

    /** 用户类型 */
    @Schema(description = "用户类型")
    @TableField("user_type")
    private String userType;

    /** 数据状态 */
    @Schema(description = "数据状态")
    @TableField("data_status")
    private String dataStatus;
}
