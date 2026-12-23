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

package cn.sinozg.applet.biz.td.factory;

import cn.sinozg.applet.biz.td.annotation.TdFieldTags;
import cn.sinozg.applet.biz.td.core.TdBaseEntity;
import cn.sinozg.applet.biz.td.enums.DbDataType;
import cn.sinozg.applet.biz.td.model.TdField;
import cn.sinozg.applet.biz.td.model.TdInsertBatchParams;
import cn.sinozg.applet.biz.td.model.TdTableInfo;
import cn.sinozg.applet.common.constant.Constants;
import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.PojoUtil;
import com.baomidou.mybatisplus.annotation.TableName;
import com.google.common.base.CaseFormat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.tuple.Triple;

/**
 * 时序数据库的缓存
 * @author xieyubin
 * @since 2026-12-22 22:26:10
 */
public class TdTableCache {

    /** 缓存，类型-是否为字段-字段 */
    private static final Map<Class<?>, TdTableInfo> TABLE_CACHE = new ConcurrentHashMap<>();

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

    /**
     * 获取表结构定义
     * @param clazz 实体对象
     * @return 表结构
     */
    public static TdTableInfo tableStructure(Class<?> clazz){
        return tableInfo(clazz);
    }


    /**
     * 通过实体对象拿到字段信息
     * @param clazz 类
     * @param fieldName 字段名称
     * @return 字段定义
     */
    public static TdField fieldByName(Class<?> clazz, String fieldName) {
        TdTableInfo info = tableInfo(clazz);
        return info.getFieldMap().get(fieldName);
    }

    /**
     * 拿到实体解析信息
     * @param clazz 实体类
     * @return 表信息
     */
    private static TdTableInfo tableInfo(Class<?> clazz) {
        TdTableInfo tableInfo = TABLE_CACHE.get(clazz);
        if (tableInfo == null) {
            TableName tm = clazz.getAnnotation(TableName.class);
            if (tm == null) {
                throw new AppException("请设置表名称！");
            }
            String tableName = tm.value();
            Map<String, TdField> map = new HashMap<>();
            List<Triple<Integer, Boolean, TdField>> list = new ArrayList<>();
            List<Field> fields = PojoUtil.allField(clazz, false);
            Field field;
            for (int i = 0, j = fields.size(); i < j; i++) {
                field = fields.get(i);
                Triple<Integer, Boolean, TdField> triple = fieldInfo(field, i);
                if (triple == null) {
                    continue;
                }
                map.put(field.getName(), triple.getRight());
                list.add(triple);
            }
            list.sort(Comparator.comparing(Triple::getLeft));
            Map<Boolean, List<TdField>> tcMap = PojoUtil.groupMapList(list, Triple::getMiddle, Triple::getRight);
            tableInfo = new TdTableInfo(tableName, map, tcMap);
            TABLE_CACHE.put(clazz, tableInfo);
        }
        return tableInfo;
    }

    /**
     * 处理字段
     * @param field 字段
     * @param index 下标记
     * @return 属性信息
     */
    private static Triple<Integer, Boolean, TdField> fieldInfo(Field field, int index) {
        TdFieldTags tft = field.getAnnotation(TdFieldTags.class);
        if (tft == null) {
            return null;
        }
        int sort = tft.sort();
        if (sort == Integer.MAX_VALUE) {
            sort = index;
        }
        int length = tft.length();
        DbDataType type = DbDataType.fromType(field.getType());
        if (type == DbDataType.STRING && length == -1) {
            length = 50;
        }
        TdField td = TdField.of(CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, field.getName()), type, length, tft);
        return Triple.of(sort, tft.tag(), td);
    }

}
