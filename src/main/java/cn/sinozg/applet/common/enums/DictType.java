package cn.sinozg.applet.common.enums;

import lombok.Getter;

/**
 * 数据字段
 * @author xieyubin
 * @since 2022-11-14 21:38:33
 */
@Getter
public enum DictType {
    /** 根 **/
    ROOT_TYPE("JBY_ROOT"),
    /** 性别 **/
    GENDER("GENDER"),
    /** 数据操作状态 **/
    OPT_DATA_STATUS("OPT_DATA_STATUS"),
    /** 登录类型 **/
    LOGIN_TYPE("LOGIN_TYPE"),
    /** 数据状态 **/
    DATA_STATUS("DATA_STATUS"),
    ICON_TYPE("ICON_TYPE"),
    ;

    private final String code;
    DictType(String code) {
        this.code = code;
    }
    public static DictType byCode (String code){
        for (DictType bt : DictType.values()) {
            if (bt.getCode().equals(code)) {
                return bt;
            }
        }
        return ROOT_TYPE;
    }
}
