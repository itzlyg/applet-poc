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

package cn.sinozg.applet.biz.td.mapper;

import cn.sinozg.applet.biz.td.model.TdChildTableDef;
import cn.sinozg.applet.biz.td.model.TdDatabaseDef;
import cn.sinozg.applet.biz.td.model.TdDdlColumnsTagDef;
import cn.sinozg.applet.biz.td.model.TdDescribeInfo;
import cn.sinozg.applet.biz.td.model.TdSetChildTagDef;
import cn.sinozg.applet.biz.td.model.TdStableSchema;
import cn.sinozg.applet.common.constant.Constants;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * TDengine 通用 DDL 基础 Mapper 接口。<p>
 * 仅封装数据库、超级表、子表以及列/TAG 的结构变更原语，不包含任何具体业务表名或字段。
 * 所有 SQL 均维护在对应的 {@code BaseTdengineDdlMapper.xml} 文件中。
 * @author xieyubin
 * @since 2026-12-22 17:34:50
 */
@InterceptorIgnore(blockAttack = Constants.IGNORE)
public interface TdDdlMapper {

    /**
     * 服务的版本
     * @return 版本
     */
    String serverVersion();

    /**
     * 创建数据库
     * @param params    数据库定义对象
     */
    void createDatabaseIfNotExists(@Param("p") TdDatabaseDef params);

    /**
     * 删除数据库（若存在）。
     *
     * @param dbName 数据库名
     */
    void dropDatabaseIfExists(@Param("dbName") String dbName);

    /**
     * 创建超级表
     * @param table 超级表名 时序列定义列表 TAG 定义列表
     */
    void createStableIfNotExists(@Param("p") TdStableSchema table);

    /**
     * 基于超级表创建子表
     *
     * @param params 子表定义对象
     */
    void createChildTableIfNotExists(@Param("p") TdChildTableDef params);

    /**
     * 为超级表新增时序列
     * @param params 批量列变更定义对象
     */
    void addStableColumns(@Param("p") TdDdlColumnsTagDef params);

    /**
     * 删除超级表中的指定时序列。
     *
     * @param params 超级表名 待删除的列名
     */
    void dropStableColumns(@Param("p") TdDdlColumnsTagDef params);

    /**
     * 修改超级表中变长时序列的类型或长度。
     *
     * @param params 修改列定义
     */
    void modifyStableColumn(@Param("p") TdDdlColumnsTagDef params);

    /**
     * 为超级表新增 TAG。
     *
     * @param params 超级表名 新 TAG 定义
     */
    void addStableTags(@Param("p") TdDdlColumnsTagDef params);

    /**
     * 删除超级表中的指定 TAG。
     *
     * @param params 超级表名 待删除的 TAG 名
     */
    void dropStableTags(@Param("p") TdDdlColumnsTagDef params);

    /**
     * 删除超级表或子表（若存在）。
     *
     * @param tableName 表名
     */
    void dropTableIfExists(@Param("tableName") String tableName);

    /**
     * 更新指定子表的 TAG 值。
     *
     * @param params 子表 TAG 值更新定义
     */
    void setChildTableTags(@Param("p") TdSetChildTagDef params);

    /**
     * 表的信息
     * @param tableName 表名称
     * @return 字段信息
     */
    List<TdDescribeInfo> tableDescribe(@Param("tableName") String tableName);
}
