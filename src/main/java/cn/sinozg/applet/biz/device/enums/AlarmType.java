package cn.sinozg.applet.biz.device.enums;

import lombok.Getter;

/**
 * @author xieyubin
 * @since 2026-12-18 16:09:11
 */
@Getter
public enum AlarmType {

    NORMAL("01", "正常"),
    WARNING("02", "预警"),
    ALERT("03", "告警"),

    ALARM_WARNING ("99", "即是告警又是预警"),
    ;

    private final String code;

    private final String desc;


    AlarmType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static AlarmType ofCode(String code) {
        for (AlarmType alarmType : AlarmType.values()) {
            if (alarmType.getCode().equals(code)) {
                return alarmType;
            }
        }
        return NORMAL;
    }
}
