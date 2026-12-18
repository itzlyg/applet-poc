package cn.sinozg.applet.biz.system.vo.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

/**
 * @author xieyubin
 * @since 2024-05-16 16:48:31:11
*/
@Data
public class UserInfoAvatarRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /** 用户ID */
    @Schema(description = "用户ID")
    @NotBlank(message = "ID不能为空！")
    private String id;

    /** 头像 */
    @Schema(description = "头像")
    private String avatar;
}
