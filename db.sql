/*
 Navicat Premium Data Transfer

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 90702 (9.7.2)
 Source Host           : 127.0.0.1:3306
 Source Schema         : poc

 Target Server Type    : MySQL
 Target Server Version : 90702 (9.7.2)
 File Encoding         : 65001

 Date: 18/12/2026 22:08:19
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '字典编码id',
  `dict_sort` int DEFAULT NULL COMMENT '字典排序',
  `dict_label` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '字典标签',
  `dict_json_label` json DEFAULT NULL COMMENT '编码名称',
  `dict_value` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '字典键值',
  `pater_value` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '父值',
  `dict_type` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '字典类型',
  `third_mapping` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '第三方映射值',
  `css_class` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '表格回显样式',
  `dict_default` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT 'N' COMMENT '是否默认;Y是 N否',
  `data_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '00' COMMENT '状态;00正常 01停用',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='字典数据表';

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
BEGIN;
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('219826388627181570', 1, '性别', NULL, 'GENDER', NULL, 'JBY_ROOT', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2023-08-30 14:32:21', '251326884839772000', '2024-11-10 18:55:17');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('219826388627181572', 1, '男', NULL, '01', NULL, 'GENDER', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2023-08-30 14:32:21', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('219826388627181573', 2, '女', NULL, '02', NULL, 'GENDER', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2023-08-30 14:32:21', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('219826388627181576', 1, '数据状态', NULL, 'DATA_STATUS', NULL, 'JBY_ROOT', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2023-08-30 14:32:21', '251326884839772000', '2024-11-10 18:55:17');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('219826388627181578', 1, '启用', NULL, '01', NULL, 'DATA_STATUS', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2023-08-30 14:32:21', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('219826388627181579', 2, '禁用', NULL, '02', NULL, 'DATA_STATUS', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2023-08-30 14:32:21', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('403557033949179904', 1, '登录类型', NULL, 'LOGIN_TYPE', NULL, 'JBY_ROOT', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-18 14:32:11', '251326884839772000', '2025-01-18 14:32:11');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('403557033949179906', 1, '登录', NULL, '00', NULL, 'LOGIN_TYPE', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-18 14:32:12', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('403557033949179907', 2, '登出', NULL, '01', NULL, 'LOGIN_TYPE', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-18 14:32:12', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('403557033949179910', 1, '操作数据状态', NULL, 'OPT_DATA_STATUS', NULL, 'JBY_ROOT', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-18 14:32:12', '251326884839772000', '2025-01-18 14:32:12');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('403557033949179912', 1, '成功', NULL, '00', NULL, 'OPT_DATA_STATUS', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-18 14:32:12', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('403557033949179913', 2, '失败', NULL, '01', NULL, 'OPT_DATA_STATUS', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-18 14:32:12', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('405749783394168832', 1, 'ICON类型', NULL, 'ICON_TYPE', NULL, 'JBY_ROOT', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-24 15:44:53', '251326884839772000', '2025-01-24 15:44:53');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('405749783394168834', 1, 'Element Plus', NULL, '01', NULL, 'ICON_TYPE', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-24 15:44:54', '251326884839772000', '2025-03-12 16:49:40');
INSERT INTO `sys_dict_data` (`id`, `dict_sort`, `dict_label`, `dict_json_label`, `dict_value`, `pater_value`, `dict_type`, `third_mapping`, `css_class`, `list_class`, `dict_default`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('405749783394168835', 2, 'SVG', NULL, '02', NULL, 'ICON_TYPE', NULL, NULL, NULL, 'N', '00', NULL, '251326884839772000', '2025-01-24 15:44:54', '251326884839772000', '2025-03-12 16:49:40');
COMMIT;

-- ----------------------------
-- Table structure for sys_login_info
-- ----------------------------
DROP TABLE IF EXISTS `sys_login_info`;
CREATE TABLE `sys_login_info` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '访问ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '用户账号',
  `login_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '登录的唯一信息',
  `ipaddr` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '登录地点',
  `browser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '浏览器类型',
  `os` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作系统',
  `msg` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '提示消息',
  `login_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '登录类型，00 登录，01登出',
  `login_time` datetime NOT NULL COMMENT '访问时间',
  `data_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '00' COMMENT '登录状态;00成功 01失败',
  `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '租户id',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='系统访问记录';

-- ----------------------------
-- Records of sys_login_info
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_opt_log_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_opt_log_data`;
CREATE TABLE `sys_opt_log_data` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `trace_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '跟踪id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '模块标题',
  `module_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '模块',
  `method_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '方法名称',
  `business_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '业务类型',
  `request_method` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '请求方式',
  `opt_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作类别',
  `opt_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作人员',
  `dept_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '部门名称',
  `opt_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '请求URL',
  `opt_ip` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '主机地址',
  `opt_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作地点',
  `data_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作状态',
  `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '租户id',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='操作、数据日志记录';

-- ----------------------------
-- Records of sys_opt_log_data
-- ----------------------------
BEGIN;
INSERT INTO `sys_opt_log_data` (`id`, `trace_id`, `title`, `module_name`, `method_name`, `business_type`, `request_method`, `opt_type`, `opt_name`, `dept_name`, `opt_url`, `opt_ip`, `opt_location`, `data_status`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656980557600677888', 'd19dae6e54694429bd6df0439c63151e', '新增设备属性定义记录', '设备属性定义接口', 'cn.sinozg.applet.controller.device.DeviceAttributesController.addDeviceAttributes()', '01', 'POST', '01', NULL, NULL, '/api/anon/device/attributes/add', '192.168.0.100', '内网IP', '00', NULL, NULL, NULL, '2026-12-18 22:06:11', NULL, '2026-12-18 22:06:11');
INSERT INTO `sys_opt_log_data` (`id`, `trace_id`, `title`, `module_name`, `method_name`, `business_type`, `request_method`, `opt_type`, `opt_name`, `dept_name`, `opt_url`, `opt_ip`, `opt_location`, `data_status`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656980604031623168', '6c4119b037fa41cc8047aa86825d91d6', '修改设备属性定义记录', '设备属性定义接口', 'cn.sinozg.applet.controller.device.DeviceAttributesController.updateDeviceAttributes()', '02', 'POST', '01', NULL, NULL, '/api/anon/device/attributes/update', '192.168.0.100', '内网IP', '00', NULL, NULL, NULL, '2026-12-18 22:06:22', NULL, '2026-12-18 22:06:22');
COMMIT;

-- ----------------------------
-- Table structure for sys_opt_log_table
-- ----------------------------
DROP TABLE IF EXISTS `sys_opt_log_table`;
CREATE TABLE `sys_opt_log_table` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `log_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '日志id',
  `id_value` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'id值',
  `id_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'id对应的字段',
  `foreign_key` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '外键id值',
  `foreign_key_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '外键字段',
  `tab_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '表名称',
  `method_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '方法ID',
  `table_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '表描述',
  `diff_mode` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '修改类型',
  `json_diff` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '对比信息',
  `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '租户id',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='数据日志操作表记录';

-- ----------------------------
-- Records of sys_opt_log_table
-- ----------------------------
BEGIN;
INSERT INTO `sys_opt_log_table` (`id`, `log_id`, `id_value`, `id_name`, `foreign_key`, `foreign_key_name`, `tab_name`, `method_id`, `table_desc`, `diff_mode`, `json_diff`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656980604040011776', '656980604031623168', '656980557269327872', 'id', NULL, NULL, 't_dev_device_attributes', 'cn.sinozg.applet.biz.device.mapper.DeviceAttributesMapper.updateById', '设备属性定义', '02', '[{\"desc\":\"告警阈值\",\"nm\":\"alertThreshold\",\"nv\":\"83.87\",\"ov\":\"73.150\"},{\"desc\":\"名称\",\"nm\":\"attributeName\",\"nv\":\"湿度（室内）\",\"ov\":\"湿度\"},{\"desc\":\"连续告警次数\",\"nm\":\"consecutiveCount\",\"nv\":\"6\",\"ov\":\"5\"},{\"desc\":\"字段类型\",\"nm\":\"dataType\",\"nv\":\"02\",\"ov\":\"01\"},{\"desc\":\"恢复正常连续的次数\",\"nm\":\"recoveryCount\",\"nv\":\"4\",\"ov\":\"3\"},{\"desc\":\"预警阈值\",\"nm\":\"warningThreshold\",\"nv\":\"56.99\",\"ov\":\"53.840\"},{\"desc\":\"连续告警窗口时间 秒\",\"nm\":\"windowTime\",\"nv\":\"150\",\"ov\":\"90\"}]', NULL, NULL, NULL, '2026-12-18 22:06:22', NULL, '2026-12-18 22:06:22');
COMMIT;

-- ----------------------------
-- Table structure for sys_opt_log_text
-- ----------------------------
DROP TABLE IF EXISTS `sys_opt_log_text`;
CREATE TABLE `sys_opt_log_text` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `log_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '日志id',
  `json_param` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '请求参数',
  `json_result` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '返回参数',
  `error_msg` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '错误消息',
  `json_all_diff` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '所有的对比数据',
  `json_diff` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '对比后的数据',
  `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '租户id',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='操作数据日志数据记录';

-- ----------------------------
-- Records of sys_opt_log_text
-- ----------------------------
BEGIN;
INSERT INTO `sys_opt_log_text` (`id`, `log_id`, `json_param`, `json_result`, `error_msg`, `json_all_diff`, `json_diff`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656980557630038016', '656980557600677888', '{\"params\":{\"alertEnable\":true,\"alertThreshold\":\"73.15\",\"attributeName\":\"湿度\",\"attributeValue\":\"humidity\",\"consecutiveCount\":5,\"dataType\":\"01\",\"deviceType\":\"01\",\"recoveryCount\":3,\"warningThreshold\":\"53.84\",\"windowTime\":90}} ', '{\"bizStatus\":\"00\",\"data\":null,\"errorInfo\":null,\"traceId\":\"d19dae6e54694429bd6df0439c63151e\"}', NULL, NULL, NULL, NULL, NULL, NULL, '2026-12-18 22:06:11', NULL, '2026-12-18 22:06:11');
INSERT INTO `sys_opt_log_text` (`id`, `log_id`, `json_param`, `json_result`, `error_msg`, `json_all_diff`, `json_diff`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656980604086149120', '656980604031623168', '{\"params\":{\"alertEnable\":true,\"alertThreshold\":\"83.87\",\"attributeName\":\"湿度（室内）\",\"consecutiveCount\":6,\"dataType\":\"02\",\"id\":\"656980557269327872\",\"recoveryCount\":4,\"warningThreshold\":\"56.99\",\"windowTime\":150}} ', '{\"bizStatus\":\"00\",\"data\":null,\"errorInfo\":null,\"traceId\":\"6c4119b037fa41cc8047aa86825d91d6\"}', NULL, '[{\"cs\":[{\"ls\":[{\"alertThreshold\":{\"ov\":\"73.150\",\"nv\":\"83.87\"},\"attributeName\":{\"ov\":\"湿度\",\"nv\":\"湿度（室内）\"},\"consecutiveCount\":{\"ov\":\"5\",\"nv\":\"6\"},\"dataType\":{\"ov\":\"01\",\"nv\":\"02\"},\"recoveryCount\":{\"ov\":\"3\",\"nv\":\"4\"},\"warningThreshold\":{\"ov\":\"53.840\",\"nv\":\"56.99\"},\"windowTime\":{\"ov\":\"90\",\"nv\":\"150\"}}],\"mode\":\"02\"}],\"desc\":\"设备属性定义\",\"fs\":{\"alertThreshold\":\"告警阈值\",\"attributeName\":\"名称\",\"consecutiveCount\":\"连续告警次数\",\"dataType\":\"字段类型\",\"recoveryCount\":\"恢复正常连续的次数\",\"warningThreshold\":\"预警阈值\",\"windowTime\":\"连续告警窗口时间 秒\"},\"ts\":null}]', '{\"cs\":[{\"ls\":[{\"alertThreshold\":{\"ov\":\"73.150\",\"nv\":\"83.87\"},\"attributeName\":{\"ov\":\"湿度\",\"nv\":\"湿度（室内）\"},\"consecutiveCount\":{\"ov\":\"5\",\"nv\":\"6\"},\"dataType\":{\"ov\":\"01\",\"nv\":\"02\"},\"recoveryCount\":{\"ov\":\"3\",\"nv\":\"4\"},\"warningThreshold\":{\"ov\":\"53.840\",\"nv\":\"56.99\"},\"windowTime\":{\"ov\":\"90\",\"nv\":\"150\"}}],\"mode\":\"02\"}],\"desc\":\"设备属性定义\",\"fs\":{\"alertThreshold\":\"告警阈值\",\"attributeName\":\"名称\",\"consecutiveCount\":\"连续告警次数\",\"dataType\":\"字段类型\",\"recoveryCount\":\"恢复正常连续的次数\",\"warningThreshold\":\"预警阈值\",\"windowTime\":\"连续告警窗口时间 秒\"},\"ts\":null}', NULL, NULL, NULL, '2026-12-18 22:06:22', NULL, '2026-12-18 22:06:22');
COMMIT;

-- ----------------------------
-- Table structure for sys_user_info
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_info`;
CREATE TABLE `sys_user_info` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '账号',
  `nick_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '昵称',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '密码',
  `phone_num` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '手机号',
  `email` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '用户邮箱',
  `sex` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '用户性别',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '头像地址',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '用户类型',
  `data_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '数据状态',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表信息';

-- ----------------------------
-- Records of sys_user_info
-- ----------------------------
BEGIN;
INSERT INTO `sys_user_info` (`id`, `user_name`, `nick_name`, `password`, `phone_num`, `email`, `sex`, `avatar`, `user_type`, `data_status`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('251326884839772000', 'admin', '超级管理员', '$2a$10$J4N5/01te.FH1pWsImXozum8esqkMDSWSd1DtKIZzPAdSNza3Kq7u', '18672797666', 'xie.y.bin@163.com', '01', '', '00', '01', NULL, NULL, '2024-08-21 12:38:16', '251326884839772000', '2025-05-11 13:00:22');
COMMIT;

-- ----------------------------
-- Table structure for sys_user_mfa_info
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_mfa_info`;
CREATE TABLE `sys_user_mfa_info` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `user_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '用户ID',
  `mfa_enable` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '是否开启mfa',
  `secret_sey` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '授权密钥',
  `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '租户id',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户授权信息';

-- ----------------------------
-- Records of sys_user_mfa_info
-- ----------------------------
BEGIN;
INSERT INTO `sys_user_mfa_info` (`id`, `user_id`, `mfa_enable`, `secret_sey`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('251326884839772001', '251326884839772000', '01', 'WJXJ267W76ELSK44WXJSJX64TQZJACNO', NULL, NULL, NULL, NULL, '251326884839772000', '2026-11-11 21:05:32');
COMMIT;

-- ----------------------------
-- Table structure for t_auth_open_api_client
-- ----------------------------
DROP TABLE IF EXISTS `t_auth_open_api_client`;
CREATE TABLE `t_auth_open_api_client` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `user_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '绑定的用户',
  `app_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '应用ID',
  `app_secret` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '应用密钥',
  `auth_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '可以访问的地址',
  `expire_time` datetime DEFAULT NULL COMMENT '过期时间',
  `access_token` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'token',
  `refresh_token` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Refresh Token',
  `expires_in` datetime DEFAULT NULL COMMENT 'Token 过期时间',
  `refresh_expires_in` datetime DEFAULT NULL COMMENT 'Refresh Token 过期时间',
  `tenant_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '租户id',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='授权客户端';

-- ----------------------------
-- Records of t_auth_open_api_client
-- ----------------------------
BEGIN;
INSERT INTO `t_auth_open_api_client` (`id`, `user_id`, `app_id`, `app_secret`, `auth_url`, `expire_time`, `access_token`, `refresh_token`, `expires_in`, `refresh_expires_in`, `tenant_id`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('639096642080952320', '251326884839772000', '2b876e87d77341f183b4be0da5b6d390', 'EGU126ekBAJc800AJfke0BLa0tKIy1pT7pHhAzX5mPa9nhjKOiOkLN6blGsTeBLx', NULL, '2026-11-10 14:10:43', '8W8FR6TdDcTnOFkrurVWm1RVjWXYadZeCrF1tucY565VWIHpR5rVXZizw3KbZohD', 'DNVCo1n3Z3olKt3qRXO3TxER0aE6njGwdceMPOQU6TMILXsss5VEQmOqYbqBj25s', '2026-11-06 16:52:05', '2026-11-10 14:10:43', NULL, NULL, '251326884839772000', '2026-10-30 13:41:53', '251326884839772000', '2026-10-30 16:52:05');
COMMIT;

-- ----------------------------
-- Table structure for t_dev_device_alert
-- ----------------------------
DROP TABLE IF EXISTS `t_dev_device_alert`;
CREATE TABLE `t_dev_device_alert` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `device_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备ID',
  `attribute_value` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '属性值',
  `alarm_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '告警类型',
  `cur_value` decimal(12,3) DEFAULT NULL COMMENT '当前值',
  `threshold_value` decimal(12,3) DEFAULT NULL COMMENT '阈值',
  `alert_time` datetime DEFAULT NULL COMMENT '告警时间',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='设备属性告警信息';

-- ----------------------------
-- Records of t_dev_device_alert
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for t_dev_device_alert_record
-- ----------------------------
DROP TABLE IF EXISTS `t_dev_device_alert_record`;
CREATE TABLE `t_dev_device_alert_record` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `device_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备ID',
  `attribute_value` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '属性值',
  `alarm_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '告警类型',
  `group_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '分组key',
  `cur_value` decimal(12,3) DEFAULT NULL COMMENT '当前值',
  `threshold_value` decimal(12,3) DEFAULT NULL COMMENT '阈值',
  `batch_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '批次号',
  `processed` int DEFAULT NULL COMMENT '已经处理',
  `repeat_group_count` int DEFAULT NULL COMMENT '当前组重复的次数',
  `first_time` bigint DEFAULT NULL COMMENT '第一次的时间戳',
  `cur_time` datetime DEFAULT NULL COMMENT '当前上报时间戳',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='设备属性告警流水';

-- ----------------------------
-- Records of t_dev_device_alert_record
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for t_dev_device_attributes
-- ----------------------------
DROP TABLE IF EXISTS `t_dev_device_attributes`;
CREATE TABLE `t_dev_device_attributes` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `device_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备类型',
  `data_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '字段类型',
  `attribute_value` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '属性值',
  `attribute_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '属性名称',
  `alert_enable` int DEFAULT NULL COMMENT '是否开启告警',
  `warning_threshold` decimal(12,3) DEFAULT NULL COMMENT '预警阈值',
  `alert_threshold` decimal(12,3) DEFAULT NULL COMMENT '告警阈值',
  `window_time` int DEFAULT NULL COMMENT '连续告警窗口时间 秒',
  `consecutive_count` int DEFAULT NULL COMMENT '连续告警次数',
  `recovery_count` int DEFAULT NULL COMMENT '恢复正常连续的次数',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='设备属性定义';

-- ----------------------------
-- Records of t_dev_device_attributes
-- ----------------------------
BEGIN;
INSERT INTO `t_dev_device_attributes` (`id`, `device_type`, `data_type`, `attribute_value`, `attribute_name`, `alert_enable`, `warning_threshold`, `alert_threshold`, `window_time`, `consecutive_count`, `recovery_count`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656980557269327872', '01', '02', 'humidity', '湿度（室内）', 1, 56.990, 83.870, 150, 6, 4, NULL, NULL, '2026-12-18 22:06:11', NULL, '2026-12-18 22:06:22');
COMMIT;

-- ----------------------------
-- Table structure for t_dev_device_ext
-- ----------------------------
DROP TABLE IF EXISTS `t_dev_device_ext`;
CREATE TABLE `t_dev_device_ext` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `did` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备ID',
  `sn` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'SN码',
  `last_heartbeat` datetime DEFAULT NULL COMMENT '最后心跳时间',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='设备扩展表';

-- ----------------------------
-- Records of t_dev_device_ext
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for t_dev_device_info
-- ----------------------------
DROP TABLE IF EXISTS `t_dev_device_info`;
CREATE TABLE `t_dev_device_info` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `iccid` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'ICC ID',
  `imei_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'IMEI编号',
  `sn` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'SN码',
  `device_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备名称',
  `device_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备类型',
  `device_model` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备型号',
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '安装位置',
  `gateway_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '网关ID',
  `bind_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '绑定用户',
  `device_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备状态',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='设备信息表';

-- ----------------------------
-- Records of t_dev_device_info
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for t_dev_device_report_log
-- ----------------------------
DROP TABLE IF EXISTS `t_dev_device_report_log`;
CREATE TABLE `t_dev_device_report_log` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `device_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '上报设备ID',
  `data_num_one` decimal(12,3) DEFAULT NULL COMMENT '上报数据1',
  `data_num_two` decimal(12,3) DEFAULT NULL COMMENT '上报数据1',
  `data_num_thr` decimal(12,3) DEFAULT NULL COMMENT '上报数据1',
  `data_num_fou` decimal(12,3) DEFAULT NULL COMMENT '上报数据1',
  `data_num_fiv` decimal(12,3) DEFAULT NULL COMMENT '上报数据1',
  `data_str_one` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '上报数据字符串1',
  `data_str_two` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '上报数据字符串2',
  `report_data` json DEFAULT NULL COMMENT '其他上报数据',
  `report_time` datetime DEFAULT NULL COMMENT '上报时间',
  `remark` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='设备数据上报流水记录';

-- ----------------------------
-- Records of t_dev_device_report_log
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for t_kafka_message_trace
-- ----------------------------
DROP TABLE IF EXISTS `t_kafka_message_trace`;
CREATE TABLE `t_kafka_message_trace` (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主键id',
  `message_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '消息ID',
  `topic` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '主题',
  `biz_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '业务类型',
  `biz_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '业务ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '消息内容',
  `send_time` datetime DEFAULT NULL COMMENT '发送时间',
  `send_partition` int DEFAULT NULL COMMENT '分区',
  `send_offset` int DEFAULT NULL COMMENT '偏移量',
  `send_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '发送状态;00待发送，01-发送成功，02-发送失败',
  `send_error_msg` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '发送错误信息',
  `consume_time` datetime DEFAULT NULL COMMENT '消费时间',
  `consume_partition` int DEFAULT NULL COMMENT '消费分区',
  `consume_offset` int DEFAULT NULL COMMENT '消费偏移量',
  `consume_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '消费状态',
  `consume_error_msg` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '消费错误信息',
  `remark` varchar(900) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `created_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '创建人',
  `created_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_by` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '更新人',
  `updated_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='kafka消息轨迹';

-- ----------------------------
-- Records of t_kafka_message_trace
-- ----------------------------
BEGIN;
INSERT INTO `t_kafka_message_trace` (`id`, `message_id`, `topic`, `biz_type`, `biz_id`, `content`, `send_time`, `send_partition`, `send_offset`, `send_status`, `send_error_msg`, `consume_time`, `consume_partition`, `consume_offset`, `consume_status`, `consume_error_msg`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656883261433270272', '656883261395521536', 'transactional_topic', '01', 'biz_id_23232', '测试咖啡粉', '2026-12-18 15:39:34', 1, 75, '01', NULL, '2026-12-18 15:39:34', 1, 75, '01', NULL, NULL, NULL, '2026-12-18 15:39:34', NULL, '2026-12-18 15:39:34');
INSERT INTO `t_kafka_message_trace` (`id`, `message_id`, `topic`, `biz_type`, `biz_id`, `content`, `send_time`, `send_partition`, `send_offset`, `send_status`, `send_error_msg`, `consume_time`, `consume_partition`, `consume_offset`, `consume_status`, `consume_error_msg`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656883261466824704', '656883261403910144', 'transactional_topic', '01', 'biz_id_23232', '测试咖啡粉', '2026-12-18 15:39:34', 1, 76, '01', NULL, '2026-12-18 15:39:34', 1, 76, '01', NULL, NULL, NULL, '2026-12-18 15:39:34', NULL, '2026-12-18 15:39:34');
INSERT INTO `t_kafka_message_trace` (`id`, `message_id`, `topic`, `biz_type`, `biz_id`, `content`, `send_time`, `send_partition`, `send_offset`, `send_status`, `send_error_msg`, `consume_time`, `consume_partition`, `consume_offset`, `consume_status`, `consume_error_msg`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656883261479407616', '656883261403910145', 'transactional_topic', '01', 'biz_id_23232', '测试咖啡粉', '2026-12-18 15:39:34', 1, 77, '01', NULL, '2026-12-18 15:39:34', 1, 77, '01', NULL, NULL, NULL, '2026-12-18 15:39:34', NULL, '2026-12-18 15:39:34');
INSERT INTO `t_kafka_message_trace` (`id`, `message_id`, `topic`, `biz_type`, `biz_id`, `content`, `send_time`, `send_partition`, `send_offset`, `send_status`, `send_error_msg`, `consume_time`, `consume_partition`, `consume_offset`, `consume_status`, `consume_error_msg`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656883261496184832', '656883261403910146', 'transactional_topic', '01', 'biz_id_23232', '测试咖啡粉', '2026-12-18 15:39:34', 1, 78, '01', NULL, '2026-12-18 15:39:34', 1, 78, '01', NULL, NULL, NULL, '2026-12-18 15:39:34', NULL, '2026-12-18 15:39:34');
INSERT INTO `t_kafka_message_trace` (`id`, `message_id`, `topic`, `biz_type`, `biz_id`, `content`, `send_time`, `send_partition`, `send_offset`, `send_status`, `send_error_msg`, `consume_time`, `consume_partition`, `consume_offset`, `consume_status`, `consume_error_msg`, `remark`, `created_by`, `created_time`, `updated_by`, `updated_time`) VALUES ('656883748807200768', '656883748798812160', 'normal_topic', '01', 'biz_id_23232', '测试咖啡粉', '2026-12-18 15:41:30', 1, 9, '00', NULL, '2026-12-18 15:41:30', 1, 9, '01', NULL, NULL, NULL, '2026-12-18 15:41:30', NULL, '2026-12-18 15:41:30');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
