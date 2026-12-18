package cn.sinozg.applet.biz.access.vo.request;

import lombok.Data;

/**
 *
 * @author xieyubin
 * @since 2026-11-11 13:03:08
 */
@Data
public class UserMfaByUidRequest {

    private String uid;

    private String mfaEnable;
}
