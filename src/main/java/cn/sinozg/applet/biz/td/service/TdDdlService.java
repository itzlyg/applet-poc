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

package cn.sinozg.applet.biz.td.service;

import cn.sinozg.applet.biz.td.core.model.TdDescribeInfo;
import cn.sinozg.applet.biz.td.core.model.TdTableField;
import java.util.List;
import java.util.Map;

/**
 * TDengine 数据库及表结构管理服务。<p>
 * 提供数据库初始化、超级表及子表管理、字段和标签维护、表结构查询等功能。
 * @author xieyubin
 * @since 2026-12-22 18:10:24
 */
public interface TdDdlService {

    /**
     * 服务的版本
     * @return 版本
     */
    String serverVersion();
    /**
     * 初始化数据库<p>
     * 数据库不存在时创建数据库，存在时根据实现逻辑进行初始化配置
     * @param databaseName 数据库名称
     * @param precision 数据库时间精度，支持 ms、us、ns
     * @param keepDays 数据保留天数
     */
    void initDatabase(String databaseName, String precision, Integer keepDays);

    /**
     * 根据实体对象 初始化超级表
     * @param clazz 实体对象
     */
    void initStable(Class<?> clazz);

    /**
     * 初始化超级表<p>
     * 创建超级表并定义数据列和标签列。
     *
     * @param tableName 超级表名称
     * @param columns 数据列定义
     * @param tags 标签列定义
     */
    void initStable(String tableName, List<TdTableField> columns, List<TdTableField> tags);

    /**
     * 初始化子表<p>
     * 创建指定超级表下的子表，并设置子表对应的标签值
     * @param stableName 超级表名称
     * @param tableName 子表名称
     * @param tagValues 标签值列表，顺序应与超级表标签定义一致
     */
    void initChildTable(String stableName, String tableName, List<Object> tagValues);

    /**
     * 为表添加数据列
     * @param tableName 表名称
     * @param columns 待添加的数据列定义
     */
    void addColumns(String tableName, List<TdTableField> columns);

    /**
     * 删除表中的数据列
     * @param tableName 表名称
     * @param columns 待删除的数据列定义
     */
    void dropColumns(String tableName, List<TdTableField> columns);

    /**
     * 为超级表添加标签列
     * @param tableName 超级表名称
     * @param tags 待添加的标签列定义
     */
    void addTags(String tableName, List<TdTableField> tags);

    /**
     * 删除超级表中的标签列
     * @param tableName 超级表名称
     * @param tags 待删除的标签列定义
     */
    void dropTags(String tableName, List<TdTableField> tags);

    /**
     * 设置表的标签值 <p>
     * 根据标签字段设置对应的标签值
     * @param tableName 子表名称
     * @param tagValue 标签字段及其对应的标签值
     */
    void setTags(String tableName, Map<TdTableField, Object> tagValue);

    /**
     * 删除指定表
     * @param tableName 表名称
     */
    void dropTable(String tableName);

    /**
     * 查询表结构<p>
     * 获取 TDengine 表的字段定义信息，包括字段名称、类型、 长度及字段备注等信息。
     * @param tableName 表名称
     * @return 表结构字段列表
     */
    List<TdDescribeInfo> tableDescribe(String tableName);
}
