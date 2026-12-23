/*
 * Copyright (C) 2020-2026, Xie YuBin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package cn.sinozg.applet.biz.td.enums;

import cn.sinozg.applet.common.exception.AppException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.Getter;

/**
 * 时序数据库类型
 * @author xieyubin
 * @since 2026-12-22 19:32:16
 */
@Getter
public enum DbDataType {
    /** int */
    INT("01", "INT", int.class, Integer.class),

    /** long */
    LONG("02", "BIGINT", long.class, Long.class),

    /** float */
    FLOAT("03", "FLOAT", float.class, Float.class),

    /** double */
    DOUBLE("04", "DOUBLE", double.class, Double.class),

    /** string */
    STRING("05", "NCHAR", String.class),

    /** boolean */
    BOOLEAN("06", "BOOL", boolean.class, Boolean.class),

    /** DECIMAL */
    DECIMAL("08", "DECIMAL", BigDecimal.class),

    /** date */
    DATE("07", "NCHAR", LocalDate.class),

    /** enum */
    ENUM("09", "TINYINT", Enum.class),
    /** timestamp */
    TIMESTAMP("99", "TIMESTAMP", LocalDateTime.class, Instant.class, Timestamp.class);
    ;
    private final String code;

    private final String tdType;

    private final Class<?>[] javaTypes;

    private static final Map<Class<?>, DbDataType> TYPE_MAP =
            Arrays.stream(values())
                    .flatMap(type -> Arrays.stream(type.javaTypes)
                            .map(javaType -> Map.entry(javaType, type)))
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

    DbDataType(String code, String tdType, Class<?>... javaTypes) {
        this.code = code;
        this.tdType = tdType;
        this.javaTypes = javaTypes;
    }

    public static DbDataType ofCode (String code){
        for (DbDataType v : values()) {
            if (v.getCode().equals(code)) {
                return v;
            }
        }
        return null;
    }
    public static DbDataType ofType (String type){
        for (DbDataType v : values()) {
            if (v.getTdType().equals(type)) {
                return v;
            }
        }
        return null;
    }

    public static DbDataType fromType(Class<?> javaType) {
        DbDataType type = TYPE_MAP.get(javaType);
        if (type != null) {
            return type;
        }
        if (javaType.isEnum()) {
            return ENUM;
        }
        throw new AppException("不支持的 Java 数据类型：" + javaType.getName() );
    }
}
