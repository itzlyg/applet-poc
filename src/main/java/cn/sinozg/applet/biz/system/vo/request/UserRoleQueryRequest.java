package cn.sinozg.applet.biz.system.vo.request;

import lombok.Data;

/**
 * 资源查询
 * @author xieyubin
 * @since 2023-04-11 22:00:36
 */
@Data
public class UserRoleQueryRequest {

    /** 资源类型 **/
    private String tp;

    /** 用户id **/
    private String uid;

    /** 用户渠道 **/
    private String channel;
}
