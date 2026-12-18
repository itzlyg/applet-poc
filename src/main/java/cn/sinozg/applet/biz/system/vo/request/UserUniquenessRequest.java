package cn.sinozg.applet.biz.system.vo.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 * @author xieyubin
 * @since 2024-11-09 19:46:28
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserUniquenessRequest {

    private String id;
    private String userName;
    private String email;
    private String phoneNum;
}
