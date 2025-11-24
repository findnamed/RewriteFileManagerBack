/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80027 (8.0.27)
 Source Host           : localhost:3306
 Source Schema         : file_manager_mp

 Target Server Type    : MySQL
 Target Server Version : 80027 (8.0.27)
 File Encoding         : 65001

 Date: 24/11/2025 14:12:13
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for file_table
-- ----------------------------
DROP TABLE IF EXISTS `file_table`;
CREATE TABLE `file_table`  (
  `file_id` bigint NOT NULL AUTO_INCREMENT COMMENT '文件id',
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件名',
  `file_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '文件类型',
  `user_id` bigint NULL DEFAULT NULL COMMENT '上传者ID',
  `file_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件路径',
  `file_describe` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件描述',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '文件上传时间',
  `del_flag` int NULL DEFAULT 0 COMMENT '是否删除',
  `is_public` int NULL DEFAULT 1 COMMENT '是否公开',
  `version` int NULL DEFAULT 1 COMMENT '乐观锁版本号',
  `update_time` datetime NULL DEFAULT NULL COMMENT '文件修改时间',
  PRIMARY KEY (`file_id`) USING BTREE,
  INDEX `user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of file_table
-- ----------------------------
INSERT INTO `file_table` VALUES (6, '2.jpg', '1', 3, '2798f7955b884a958257c6c23698310dFILENAME.jpg', '无', '2025-11-24 13:53:00', 1, 1, 1, '2025-11-24 13:53:01');
INSERT INTO `file_table` VALUES (7, '05a958f9e957dfb712b4a925dfc06dc.jpg', '1', 3, 'a2b82addf98c498992ccf8a5f088dbc2FILENAME.jpg', '无', '2025-09-02 15:13:44', 0, 1, 1, NULL);
INSERT INTO `file_table` VALUES (8, '06c03cd9470153f43b721260b84ba3c.jpg', '1', 12, '4eefbf8a5dd845c8814c228f244788acFILENAME.jpg', '无', '2025-11-24 13:52:54', 1, 1, 1, '2025-11-24 13:52:55');
INSERT INTO `file_table` VALUES (9, '9.jpg', '1', 2, '74134053dfe3469dbac0fe3e7584bdd0FILENAME.jpg', '无', '2025-11-24 13:52:50', 1, 1, 1, '2025-11-24 13:52:51');
INSERT INTO `file_table` VALUES (10, '9.jpg', '1', 3, 'd5edf368075c40b1ba18eae5eb1ead0fFILENAME.jpg', '无', '2025-09-02 15:14:16', 0, 1, 1, NULL);
INSERT INTO `file_table` VALUES (11, 'log.jpg', '1', 3, '2d48eed5f3c4442fba1912f4aba0b027FILENAME.jpg', '测试log', '2025-09-02 16:54:39', 0, 1, 1, NULL);
INSERT INTO `file_table` VALUES (12, 'ace.png', '1', 3, 'b6ae84294a1c471e97e674784cbdd6caFILENAME.png', '测试log', '2025-11-24 13:52:19', 1, 1, 1, '2025-11-24 13:52:20');
INSERT INTO `file_table` VALUES (13, 'ae.jpg', '1', 3, '3aa113b6a6df475f8118d28bac77c068FILENAME.jpg', '无1', '2025-09-02 16:56:53', 0, 1, 1, NULL);
INSERT INTO `file_table` VALUES (14, '测试.jpg', '1', 3, '896e250e08a4489d93abbba1ab6a1ca4FILENAME.jpg', '无1', '2025-11-24 13:52:41', 1, 1, 1, '2025-11-24 13:52:42');
INSERT INTO `file_table` VALUES (15, '测.jpg', '1', 3, '52c5991251cb4298b15726bc074c2850FILENAME.jpg', '无1', '2025-11-24 13:52:29', 1, 1, 1, '2025-11-24 13:52:30');
INSERT INTO `file_table` VALUES (16, '9.jpg', '1', 3, 'b49f9a574e694a9db0e0598fb40a9bf9FILENAME.jpg', '无1', '2025-11-24 13:52:31', 1, 1, 1, '2025-11-24 13:52:31');
INSERT INTO `file_table` VALUES (17, '测试114514.jpg', '1', 3, 'd5e19b8b308242b7a9f622733e5eec63FILENAME.jpg', '114514', '2025-09-04 15:30:19', 1, 1, 1, '2025-09-04 15:30:20');
INSERT INTO `file_table` VALUES (18, '测试.jpg', '1', 3, 'e7a11c4ae1734be9b09db44d32f4d115FILENAME.jpg', '111', '2025-09-04 15:28:35', 1, 1, 1, '2025-09-04 15:28:35');
INSERT INTO `file_table` VALUES (19, '中文.jpg', '1', 15, '0b6f49ce4e9e4e7e8a818d8dff11592eFILENAME.jpg', '23', '2025-11-24 13:52:36', 1, 1, 1, '2025-11-24 13:52:37');
INSERT INTO `file_table` VALUES (20, 'air.jpg', '1', 15, 'f2d7a70443a24d33be00e377200977d1FILENAME.jpg', '', '2025-09-04 16:09:41', 1, 1, 1, '2025-09-04 16:09:41');
INSERT INTO `file_table` VALUES (21, 'OIP-C.jpg', '1', 15, 'e3dd5f203f684f99a61e1e63822d443fFILENAME.jpg', '', '2025-09-04 16:17:52', 1, 1, 1, '2025-09-04 16:17:53');
INSERT INTO `file_table` VALUES (22, '9.jpg', '1', 15, '400ec4c5d1aa41438c109580dbf94371FILENAME.jpg', '', '2025-09-04 21:18:44', 1, 1, 1, '2025-09-04 21:18:44');
INSERT INTO `file_table` VALUES (23, 'air.jpg', '1', 15, '63c9c2bc3b3647d1b8d5183679aa87daFILENAME.jpg', '', '2025-09-04 21:31:22', 1, 1, 1, '2025-09-04 21:31:22');
INSERT INTO `file_table` VALUES (24, '2.jpg', '1', 2, 'c154845c983547e68d152c34cc09598aFILENAME.jpg', '123', '2025-09-05 15:07:29', 0, 1, 1, '2025-09-05 15:07:29');
INSERT INTO `file_table` VALUES (25, '123.txt', '4', 15, '8aeefd25198447aabf392322559187bdFILENAME.txt', '文件类型', '2025-09-05 16:22:58', 0, 1, 1, '2025-09-05 16:22:58');
INSERT INTO `file_table` VALUES (26, 'active1.png', '1', 15, 'c15d28bff9ea4d68b432e6bb6b374162FILENAME.png', 'ccc', '2025-09-06 14:42:32', 1, 1, 1, '2025-09-06 14:42:33');
INSERT INTO `file_table` VALUES (27, 'log.jpg', '1', 28, '85167d8f8e6845cf88aa2572fe8a6ecfFILENAME.jpg', '测试', '2025-09-06 14:39:50', 1, 1, 1, '2025-09-06 14:39:50');

-- ----------------------------
-- Table structure for sys_collection
-- ----------------------------
DROP TABLE IF EXISTS `sys_collection`;
CREATE TABLE `sys_collection`  (
  `collection_id` bigint NOT NULL AUTO_INCREMENT COMMENT '收藏表id',
  `user_id` bigint NULL DEFAULT NULL COMMENT '用户id',
  `del_flag` int NULL DEFAULT 0 COMMENT '0表示收藏，1表示取消收藏',
  `file_id` bigint NULL DEFAULT NULL COMMENT '文件id',
  PRIMARY KEY (`collection_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_collection
-- ----------------------------
INSERT INTO `sys_collection` VALUES (1, 3, 0, 18);
INSERT INTO `sys_collection` VALUES (6, 3, 0, 17);
INSERT INTO `sys_collection` VALUES (7, 15, 1, 16);
INSERT INTO `sys_collection` VALUES (12, 15, 1, 22);
INSERT INTO `sys_collection` VALUES (13, 15, 1, 19);
INSERT INTO `sys_collection` VALUES (14, 15, 1, 15);
INSERT INTO `sys_collection` VALUES (15, 15, 1, 14);
INSERT INTO `sys_collection` VALUES (16, 15, 1, 13);
INSERT INTO `sys_collection` VALUES (17, 15, 0, 23);
INSERT INTO `sys_collection` VALUES (18, 17, 0, 19);
INSERT INTO `sys_collection` VALUES (19, 27, 0, 26);
INSERT INTO `sys_collection` VALUES (20, 28, 0, 24);
INSERT INTO `sys_collection` VALUES (21, 2, 0, 26);
INSERT INTO `sys_collection` VALUES (22, 2, 0, 16);

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `menu_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'NULL' COMMENT '菜单名',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '组件路径',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` bigint NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_by` bigint NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `del_flag` int NULL DEFAULT 0 COMMENT '是否删除（0未删除 1已删除）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '菜单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '文件上传权限', 'upload', 'system/upload/index', '0', '0', 'system:file:upload', '#', NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `sys_menu` VALUES (2, '文件编辑权限', 'editFile', 'system/edit/index', '0', '0', 'system:file:edit', '#', NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `sys_menu` VALUES (3, '文件删除权限', 'delFile', 'system/del/index', '0', '0', 'system:file:del', '#', NULL, NULL, NULL, NULL, 0, NULL);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '角色权限字符串',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '角色状态（0正常 1停用）',
  `del_flag` int NULL DEFAULT 0 COMMENT 'del_flag',
  `create_by` bigint NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_by` bigint NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '管理员', 'admin', '0', 0, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `menu_id` bigint NOT NULL DEFAULT 0 COMMENT '菜单id',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (1, 1);
INSERT INTO `sys_role_menu` VALUES (1, 2);
INSERT INTO `sys_role_menu` VALUES (1, 3);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'NULL' COMMENT '用户名',
  `nick_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'NULL' COMMENT '昵称',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'NULL' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '账号状态（0正常 1停用）',
  `email` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phonenumber` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '2' COMMENT '用户性别（0男，1女，2未知）',
  `avatar` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `user_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '用户类型（0管理员，1普通用户）',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建人的用户id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除标志（0代表未删除，1代表已删除）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'root', 'root', '$2a$10$efY1Dpk3GB7tejcObYaGy.hFO45UjcSwxO4UvC1kSGHfeeIJvbS0i', '0', '123456@qq.com', NULL, '0', 'avatar.jpg', '1', NULL, NULL, NULL, '2025-11-24 13:31:11', 0);
INSERT INTO `sys_user` VALUES (2, '测试', '测试账号', '$2a$10$KrQhvsSfy4NNV.23K7RW9.fpiXt9xGxbqSOEKqJphOZROu3M2Rp6C', '0', '148@qq.com', '1234', '0', '75622508acca45f1a824975cd1d16c41AVATAR.jpg', '1', NULL, NULL, NULL, '2025-09-06 16:14:50', 0);
INSERT INTO `sys_user` VALUES (3, 'NULL', '123', '$2a$10$efY1Dpk3GB7tejcObYaGy.hFO45UjcSwxO4UvC1kSGHfeeIJvbS0i', '0', '1234', NULL, NULL, '1d2c3ffac2ef44fe869b113c4ad2667aAVATAR.jpg', '1', NULL, '2025-08-26 19:36:57', NULL, '2025-09-05 17:24:43', 0);
INSERT INTO `sys_user` VALUES (15, 'NULL', '114514', '$2a$10$tOrvW3iEvrLnI/RbLvunUujvi7me1rLp.UEXFm4CCzDoUNi.abpMu', '0', '147@qq.com', '42452355', '1', 'c7601986b652427096071aeb06e8b738AVATAR.png', '1', NULL, '2025-09-04 13:29:55', NULL, '2025-09-06 13:59:20', 0);
INSERT INTO `sys_user` VALUES (27, 'NULL', '123@qq.com', '$2a$10$yCsm/8693LFqFPtubc30DuurJ6dA5onBxjSn1E/EgbYPD6jo6ufm.', '0', '123@qq.com', '22', '2', 'avatar.jpg', '1', NULL, '2025-09-06 14:37:26', NULL, '2025-09-06 14:38:11', 0);
INSERT INTO `sys_user` VALUES (28, 'findnamed', 'StarLess', '$2a$10$xZ4rtsSyAlJ/mmCjZF7WleaMmm8fqFXvV0.h0vM5RmQHIRNSu5TJe', '0', '251861@qq.com', NULL, '2', 'https://avatars.githubusercontent.com/u/107232697?v=4', '1', NULL, '2025-09-06 14:38:40', NULL, '2025-11-24 13:27:24', 0);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `role_id` bigint NOT NULL DEFAULT 0 COMMENT '角色id',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 1);
INSERT INTO `sys_user_role` VALUES (3, 1);

SET FOREIGN_KEY_CHECKS = 1;
