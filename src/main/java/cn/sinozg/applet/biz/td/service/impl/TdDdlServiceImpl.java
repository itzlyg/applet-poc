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

package cn.sinozg.applet.biz.td.service.impl;

import cn.sinozg.applet.biz.td.core.DbDataType;
import cn.sinozg.applet.biz.td.core.TdContext;
import cn.sinozg.applet.biz.td.core.TdUtil;
import cn.sinozg.applet.biz.td.core.model.TdDdlChildTable;
import cn.sinozg.applet.biz.td.core.model.TdDdlColumnTag;
import cn.sinozg.applet.biz.td.core.model.TdDdlDatabase;
import cn.sinozg.applet.biz.td.core.model.TdDdlSetChildTag;
import cn.sinozg.applet.biz.td.core.model.TdDdlStable;
import cn.sinozg.applet.biz.td.core.model.TdDescribeInfo;
import cn.sinozg.applet.biz.td.core.model.TdTableField;
import cn.sinozg.applet.biz.td.core.model.TdTableInfo;
import cn.sinozg.applet.biz.td.factory.TdTableCache;
import cn.sinozg.applet.biz.td.mapper.TdDdlMapper;
import cn.sinozg.applet.biz.td.service.TdDdlService;
import cn.sinozg.applet.common.exception.AppException;
import com.baomidou.dynamic.datasource.annotation.DS;
import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 *
 * @author xieyubin
 * @since 2026-12-22 18:14:24
 */
@Slf4j
@Service
@DS(TdContext.DB_NAME)
public class TdDdlServiceImpl implements TdDdlService {
    /**
     * 通用 DDL 基础 Mapper。
     */
    @Resource
    private TdDdlMapper ddlMapper;

    public String serverVersion(){
        String serverVersion = ddlMapper.serverVersion();
        log.info("serverVersion:{}", serverVersion);
        return serverVersion;
    }

    /**
     * 幂等初始化数据库
     * @param databaseName 数据库名称
     * @param precision 时间戳精度
     * @param keepDays 数据保留天数
     */
    @Override
    public void initDatabase(String databaseName, String precision, Integer keepDays) {
        TdDdlDatabase params = new TdDdlDatabase(databaseName, keepDays, precision);
        ddlMapper.createDatabaseIfNotExists(params);
    }

    @Override
    public void initStable(Class<?> clazz) {
        TdTableInfo tableInfo = TdTableCache.tableStructure(clazz);
        initStable(tableInfo.getSuperTable(), tableInfo.getColumnFields(), tableInfo.getTagFields());
    }

    /**
     * 幂等初始化超级表
     * @param tableName 表名称
     * @param columns 字段信息
     * @param tags tags
     */
    @Override
    public void initStable(String tableName, List<TdTableField> columns, List<TdTableField> tags) {
        TdDdlStable params = new TdDdlStable(tableName, columnTagInfos(columns), columnTagInfos(tags));
        ddlMapper.createStableIfNotExists(params);
    }

    /**
     * 初始化子表
     * @param stableName 超级表
     * @param tableName 表名称
     * @param tagValues TAG 值
     */
    @Override
    public void initChildTable(String stableName, String tableName, List<Object> tagValues) {
        TdDdlChildTable params = new TdDdlChildTable(stableName, tableName, tagValues);
        ddlMapper.createChildTableIfNotExists(params);
    }

    /**
     * 批量新增超级表时序列
     * @param tableName 超级表名
     * @param columns 列定义对象
     */
    @Override
    public void addColumns(String tableName, List<TdTableField> columns) {
        TdDdlColumnTag params = new TdDdlColumnTag(tableName, columnTagInfos(columns));
        ddlMapper.addStableColumns(params);
    }

    /**
     * 批量删除超级表时序列
     * @param tableName 超级表名
     * @param columns 列定义对象
     */
    @Override
    public void dropColumns(String tableName, List<TdTableField> columns) {
        TdDdlColumnTag params = new TdDdlColumnTag(tableName, columnTagInfos(columns, true));
        ddlMapper.dropStableColumns(params);
    }

    /**
     * 批量新增超级表
     * @param tableName 超级表名
     * @param tags TAG 定义对象
     */
    @Override
    public void addTags(String tableName, List<TdTableField> tags) {
        TdDdlColumnTag params = new TdDdlColumnTag(tableName, columnTagInfos(tags));
        ddlMapper.addStableTags(params);
    }

    /**
     * 批量删除超级表
     * @param tableName 超级表名
     * @param tags TAG 定义对象
     */
    @Override
    public void dropTags(String tableName, List<TdTableField> tags) {
        TdDdlColumnTag params = new TdDdlColumnTag(tableName, columnTagInfos(tags, true));
        ddlMapper.dropStableTags(params);
    }

    /**
     * 更新指定子表的 TAG 值
     * @param tableName 子表名称
     * @param tagValue tag 和对应的value
     */
    @Override
    public void setTags(String tableName, Map<TdTableField, Object> tagValue) {
        TdDdlSetChildTag params = TdDdlSetChildTag.of(tableName, tagValue);
        ddlMapper.setChildTableTags(params);
    }

    /**
     * 幂等删除超级表或子表。
     *
     * @param tableName 表名
     */
    @Override
    public void dropTable(String tableName) {
        if (StringUtils.isBlank(tableName)) {
            throw new AppException("表名称不能为空！");
        }
        ddlMapper.dropTableIfExists(tableName);
    }

    @Override
    public List<TdDescribeInfo> tableDescribe(String tableName) {
        return ddlMapper.tableDescribe(tableName);
    }

    /**
     * 获取到字段信息
     * @param fields 字段信息
     * @return 字段信息
     */
    private List<String> columnTagInfos(List<TdTableField> fields) {
        return columnTagInfos(fields, false);
    }

    /**
     * 获取到字段信息
     * @param fields 字段信息
     * @param drop 是否为删除
     * @return 字段信息
     */
    private List<String> columnTagInfos(List<TdTableField> fields, boolean drop) {
        List<String> list = new ArrayList<>();
        for (TdTableField field : fields) {
            TdUtil.requireValidIdentifier(field.name(), "字段名称");
            list.add(columnTagInfo(field, drop));
        }
        return list;
    }

    /**
     * 获取到字段信息
     * @param f 字段
     * @param drop 删除
     * @return sql
     */
    private String columnTagInfo (TdTableField f, boolean drop){
        StringBuilder sql = new StringBuilder();
        sql.append(f.name()).append(StringUtils.SPACE);
        if (!drop) {
            sql.append(f.type().getTdType());
            // DECIMAL
            if (f.type() == DbDataType.DECIMAL) {
                sql.append("(").append(f.precision()).append(", ").append(f.scale()).append(")");
            } else if (f.length() > 0) {
                sql.append("(").append(f.length()).append(")");
            }
        }
        return sql.toString();
    }
}
