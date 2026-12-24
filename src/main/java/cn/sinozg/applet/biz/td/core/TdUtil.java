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

package cn.sinozg.applet.biz.td.core;

import cn.sinozg.applet.biz.td.core.model.TdInsertBatchParams;
import cn.sinozg.applet.common.constant.Constants;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PojoUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Pattern;
import org.apache.commons.collections4.CollectionUtils;

/**
 * TDengine SQL 标识符与数据类型校验器。 <p>
 * 由于库名、超级表名、子表名、列名、TAG 名以及字段类型无法通过 JDBC 预编译占位符传入，
 * 在进入 MyBatis XML（{@code ${...}}）前必须通过本类进行严格白名单校验，防止 SQL 注入。
 * @author xieyubin
 * @since 2026-12-22 17:31:22
 */
public class TdUtil {

    /**
     * 合法标识符正则：字母或下划线开头，后接字母、数字或下划线，长度 1~64。
     */
    private static final Pattern IDENTIFIER_PATTERN = Pattern.compile("^[a-zA-Z_][a-zA-Z0-9_]{0,63}$");

    /**
     * 合法数据类型正则：全大写类型名，可选括号精度（如 {@code NCHAR(64)}、{@code DECIMAL(10,2)}）。
     */
    private static final Pattern TYPE_PATTERN = Pattern.compile("^[A-Z]+(\\([0-9]+(,[0-9]+)?\\))?$");

    /**
     * 工具类私有构造方法，禁止实例化。
     */
    private TdUtil() {
    }

    /**
     * 校验库名、超级表名、子表名、列名或 TAG 名是否合法。
     *
     * @param identifier 待校验的标识符
     * @param label      参数语义标签，用于异常信息定位
     * @return 校验通过后的原标识符字符串
     * @throws AppException 标识符为空或不符合白名单规则时抛出
     */
    public static String requireValidIdentifier(String identifier, String label) {
        if (identifier == null || !IDENTIFIER_PATTERN.matcher(identifier).matches()) {
            throw new AppException("非法 TDengine 标识符 [" + label + "]: " + identifier);
        }
        return identifier;
    }

    /**
     * 校验列或 TAG 的数据类型定义是否合法，并统一归一化为大写。
     *
     * @param dataType 待校验的数据类型字符串（例如 {@code TIMESTAMP}、{@code DOUBLE}、{@code NCHAR(64)}）
     * @param label    参数语义标签，用于异常信息定位
     * @return 归一化后的大写数据类型字符串
     * @throws AppException 数据类型为空或不符合白名单规则时抛出
     */
    public static String requireValidType(String dataType, String label) {
        if (dataType == null) {
            throw new AppException("TDengine 数据类型不能为空 [" + label + "]");
        }
        String normalized = dataType.trim().toUpperCase();
        if (!TYPE_PATTERN.matcher(normalized).matches()) {
            throw new AppException("非法 TDengine 数据类型 [" + label + "]: " + dataType);
        }
        return normalized;
    }


    /**
     * 将实体集合按子表分组转换为 TdInsertBatchParams 列表。
     *
     * @param list           原始实体集合
     * @param tagGetter Tag的get方法
     * @param <E>            实体类型
     * @return 批量插入参数列表
     */
    public static <E extends TdBaseEntity> List<TdInsertBatchParams<E>> batchParams(List<E> list, List<Function<E, Object>> tagGetter) {
        if (CollectionUtils.isEmpty(list) || CollectionUtils.isEmpty(tagGetter)) {
            throw new AppException("数据和TAG不能为空！");
        }
        Map<String, List<E>> subMap = PojoUtil.groupMap(list, TdBaseEntity::getSubTable);
        List<TdInsertBatchParams<E>> result = new ArrayList<>();
        E first;
        Function<E, String> tagKey = v -> {
            StringBuilder key = new StringBuilder();
            for (Function<E, Object> f : tagGetter) {
                key.append(f.apply(v)).append(Constants.COMMA);
            }
            return key.toString();
        };
        Map<String, List<E>> tagMap;
        for (Map.Entry<String, List<E>> e : subMap.entrySet()) {
            tagMap = PojoUtil.groupMap(e.getValue(), tagKey);
            if (tagMap.size() > 1) {
                throw new AppException("一个子表的TAG只可以有一组！");
            }
            first = e.getValue().getFirst();
            TdInsertBatchParams<E> params = new TdInsertBatchParams<>();
            params.setSubTable(first.getSubTable());
            params.setTag(first);
            params.setValues(e.getValue());
            result.add(params);
        }
        return result;
    }
}
