/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80045
 Source Host           : localhost:3306
 Source Schema         : stoma

 Target Server Type    : MySQL
 Target Server Version : 80045
 File Encoding         : 65001

 Date: 16/12/2026 10:40:31
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for active_info
-- ----------------------------
DROP TABLE IF EXISTS `active_info`;
CREATE TABLE `active_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '知识推送表',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标题',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '推送内容',
  `end_time` datetime NOT NULL COMMENT '活动结束时间',
  `begin_time` datetime NOT NULL COMMENT '活动开始时间',
  `person_number` int NULL DEFAULT NULL COMMENT '招募人数',
  `publisher_id` bigint NOT NULL COMMENT '发布者id',
  `publisher_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '发布人名称',
  `hospital_id` int NOT NULL COMMENT '医院id',
  `reading` int NULL DEFAULT 0 COMMENT '阅读量',
  `attention` int NULL DEFAULT 0 COMMENT '关注度',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '000001' COMMENT '发布状态：000001审核中,000002审核通过,000003审核失败',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  `fileurl` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '封面',
  `remark1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `ramark2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '活动表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of active_info
-- ----------------------------
INSERT INTO `active_info` VALUES (7, '“胃”您守护，健康“肠”伴——打造“五心”精品护理', '<p>重医附一院胃肠外科是重庆市胃肠外科疾病治疗中心、国家重点临床专科、重庆市普通外科（含肝胰小肠移植）医疗质量控制中心。在重庆市率先开展腹腔镜结直肠手术，直肠癌保肛率、胃肠道肿瘤的生存率均属国内先进水平。</p><p>科室现有三个病区，开放床位210张，重医附一院第一分院虎头岩院区实行垂直一体化管理，与院本部同质化，现开放床位45张。年手术台次2000余台，其中胃癌根治术300余例/年，结直肠癌根治术1300余例/年，肛直肠良性疾病600余例/年，微创手术率95%以上。</p><p>专科硬件及专科技术2</p><p>率先在重庆市开展腹腔镜结直肠手术，腹腔镜胃手术，直肠癌保肛率、胃肠道肿瘤的生存率均属国内先进水平。2016年，我院开展首台腹腔镜辅助下经腹经肛全直肠系膜切除术（Ta-TME），开启了重庆市直肠癌超低位保肛的新篇章。同年成功开展重庆首例完全机器人结直肠癌根治术。2021年4月开展胃肠道肿瘤转移性腹膜癌综合治疗研讨会暨重医附一院胃肠外科热灌注治疗启动会，开展腹腔热灌注化疗，至今已累计承接热灌注治疗800余人次。</p><p>在肿瘤多学科综合治疗（MDT）领域，我科大肠癌MDT是重庆市乃至西南地区成立最早、设置最为齐全的MDT，也是重庆市唯一全国MDT示范推广基地。</p><p><br></p><p>科研及培训能力</p><p>胃肠外科现有医生31人，其中教授13人，副教授9人，博士学位获得者18人，其中14人出国留学1～2年，包括德国科隆大学医学院、日本鸟取大学医学部、英国伦敦大学癌症研究所、美国芝加哥大学医学中心、美国密西西比大学医学中心。胃肠外科具有硕士、博士学位授予权，已培养硕士研究生180余人，博士生30余人。</p><p>我科在胃肠道肿瘤基础及临床研究方面稳步前进，每年均有获得国家级、省部级科研项目资助，已获中国新型专利多项，科研课题50余项，发表论文300余篇，其中SCI论文100余篇。</p><p>护理团队</p><p>我科是全国肠造口护理联盟副盟主单位、西部肠造口联盟副盟主单位，中华护理学会伤口造口失禁专科护士京外实习基地、重庆市护理学会伤口造口失禁专科护士实习基地负责单位，已累计培养全国各地学员267人；2022年获批“重庆国际造口治疗师学校”，成为全国第15所国际造口治疗师学校。2011年至今承担医院伤口造口门诊，门诊量累计达3万人次，承担院内院外会诊超1000次，每周和每季度的“阳光之家”患教活动打造了良好区域护理品牌，辐射西南等25省市，为广大造口伤口失禁患者带来福音。</p><p><br></p><p>特色医疗</p><p>腹腔镜消化道肿瘤手术（包括胃癌、胃肠道间质瘤、结肠癌、直肠癌、结直肠腺瘤、结肠多发性息肉等良恶性肿瘤）</p><p>3D单孔腹腔镜手术</p><p>达芬奇机器人系统下结直肠癌根治术及胃癌根治术</p><p>腹部外科疑难病诊疗炎症性肠病外科治疗</p><p>腹腔/腹膜后巨大肿瘤切除术</p><p>胃肠道肿瘤介入治疗</p><p>胃食管反流及食管裂孔疝微创手术治疗</p><p>胃肠道内镜下微创手术</p><p>肥胖及2型糖尿病综合治疗</p><p>规范化胃肠道间质瘤综合治疗</p><p>胃肠动力检测（食道测压、食道PH检测，肛门直肠测压）</p><p>特色手术</p><p>腹腔镜胃癌、结直肠癌根治手术</p><p>单孔腹腔镜手术</p><p>胃肠道肿瘤介入治疗</p><p>减重及代谢性疾病手术</p><p>经肛直肠微创手术</p><p>腹腔/腹膜后巨大肿瘤切除术</p><p>胃食管反流微创手术治疗</p><p>吻合器痔上黏膜环切术（PPH）</p><p>内镜下肠道超微创手术</p><p>肠道支架缓解梗阻</p><p>内镜下痔套扎/硬化注射术</p><p>全盆腔脏器切除手术</p>', '2024-07-31 00:00:00', '2024-07-01 00:00:00', 100, 1, 'admin', 1, 22, 0, '2024-07-17 12:13:48', 1, '2024-07-17 12:13:52', '000002', 0, 'upload/751034ca80e54afe81d736ce07ee8e7a.png', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_dependents_info
-- ----------------------------
DROP TABLE IF EXISTS `base_dependents_info`;
CREATE TABLE `base_dependents_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '家属表主键',
  `patient_id` int NOT NULL COMMENT '患者id',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '姓名',
  `phone_number` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '手机号',
  `relation` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '与患者的关系',
  `create_user_id` int UNSIGNED NULL DEFAULT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int UNSIGNED NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NULL DEFAULT 0 COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '留白',
  `remark2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '家属表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of base_dependents_info
-- ----------------------------
INSERT INTO `base_dependents_info` VALUES (3, 109, '付1', '15088889990', '配偶', NULL, '2024-07-17 12:38:14', NULL, '2026-12-16 10:30:07', 0, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_nurse_info
-- ----------------------------
DROP TABLE IF EXISTS `base_nurse_info`;
CREATE TABLE `base_nurse_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '   ',
  `user_id` int UNSIGNED NOT NULL COMMENT '用户表id ',
  `nurse_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '护士姓名',
  `age` datetime NOT NULL COMMENT '年龄（存出生年月）',
  `sex` tinyint(1) NOT NULL COMMENT '性别，1男，0女',
  `department_id` int NULL DEFAULT NULL COMMENT '科室id',
  `position` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职称（数据字典）',
  `introduce` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '简介',
  `create_user_id` int NULL DEFAULT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NULL DEFAULT NULL COMMENT '版本号',
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 43 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '护士表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of base_nurse_info
-- ----------------------------
INSERT INTO `base_nurse_info` VALUES (33, 105, NULL, '1984-01-01 00:00:00', 0, 12, 'NurseDirector', '肠外科护士长', 1, '2024-07-16 13:13:49', 1, '2024-07-16 13:13:49', NULL, NULL, NULL);
INSERT INTO `base_nurse_info` VALUES (35, 107, NULL, '1990-01-01 00:00:00', 0, 12, 'SeniorNurse', '肠外科', 1, '2024-07-16 13:15:03', 1, '2024-07-16 13:16:26', NULL, NULL, NULL);
INSERT INTO `base_nurse_info` VALUES (37, 122, NULL, '1983-01-01 00:00:00', 0, 12, 'NurseDeputyDirector', NULL, 106, '2024-08-30 11:20:39', 106, '2024-08-30 11:20:39', NULL, NULL, NULL);
INSERT INTO `base_nurse_info` VALUES (39, 123, NULL, '1988-01-01 00:00:00', 0, 12, 'NurseInCharge', NULL, 106, '2024-08-30 11:21:51', 106, '2024-08-30 11:21:51', NULL, NULL, NULL);
INSERT INTO `base_nurse_info` VALUES (40, 137, NULL, '1991-01-10 00:00:00', 0, 12, 'NurseInCharge', NULL, 105, '2024-08-30 15:15:44', 105, '2024-08-30 15:15:44', NULL, NULL, NULL);
INSERT INTO `base_nurse_info` VALUES (41, 163, NULL, '2000-01-01 00:00:00', 0, 12, 'Nurse', NULL, 1, '2025-04-30 15:44:47', 1, '2025-04-30 15:44:47', NULL, NULL, NULL);
INSERT INTO `base_nurse_info` VALUES (42, 164, NULL, '1998-01-01 00:00:00', 0, 12, 'Nurse', NULL, 1, '2025-04-30 15:48:44', 1, '2025-04-30 15:48:44', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_nurse_patient
-- ----------------------------
DROP TABLE IF EXISTS `base_nurse_patient`;
CREATE TABLE `base_nurse_patient`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '患者和护士的关联表',
  `patient_id` int NOT NULL COMMENT '患者表id',
  `nurse_id` int NOT NULL COMMENT '护士表id',
  `begin_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '护理开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '护理结束时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 98 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '患者与护士的关联表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of base_nurse_patient
-- ----------------------------
INSERT INTO `base_nurse_patient` VALUES (48, 109, 106, '2024-07-16 16:55:44', NULL);
INSERT INTO `base_nurse_patient` VALUES (49, 110, 106, '2024-07-16 17:25:58', NULL);
INSERT INTO `base_nurse_patient` VALUES (50, 111, 106, '2024-08-30 10:41:23', NULL);
INSERT INTO `base_nurse_patient` VALUES (60, 121, 106, '2024-08-30 11:02:02', NULL);
INSERT INTO `base_nurse_patient` VALUES (61, 125, 106, '2024-08-30 11:27:11', NULL);
INSERT INTO `base_nurse_patient` VALUES (65, 129, 106, '2024-08-30 11:37:32', NULL);
INSERT INTO `base_nurse_patient` VALUES (69, 133, 106, '2024-08-30 11:50:14', NULL);
INSERT INTO `base_nurse_patient` VALUES (70, 134, 105, '2024-08-30 11:57:56', NULL);
INSERT INTO `base_nurse_patient` VALUES (71, 135, 105, '2024-08-30 12:07:44', NULL);
INSERT INTO `base_nurse_patient` VALUES (72, 136, 122, '2024-08-30 12:18:09', NULL);
INSERT INTO `base_nurse_patient` VALUES (73, 138, 106, '2025-02-08 11:30:56', NULL);
INSERT INTO `base_nurse_patient` VALUES (85, 150, 108, '2025-03-06 11:01:29', NULL);
INSERT INTO `base_nurse_patient` VALUES (86, 151, 108, '2025-03-06 11:09:14', NULL);
INSERT INTO `base_nurse_patient` VALUES (87, 152, 108, '2025-03-06 11:15:41', NULL);
INSERT INTO `base_nurse_patient` VALUES (88, 153, 108, '2025-03-06 12:27:49', NULL);
INSERT INTO `base_nurse_patient` VALUES (89, 154, 108, '2025-03-06 15:35:10', NULL);
INSERT INTO `base_nurse_patient` VALUES (90, 155, 105, '2025-04-17 08:43:19', NULL);
INSERT INTO `base_nurse_patient` VALUES (91, 156, 123, '2025-04-17 08:53:16', NULL);
INSERT INTO `base_nurse_patient` VALUES (92, 157, 106, '2025-04-18 12:55:25', NULL);
INSERT INTO `base_nurse_patient` VALUES (93, 158, 123, '2025-04-21 10:23:05', NULL);
INSERT INTO `base_nurse_patient` VALUES (94, 159, 123, '2025-04-21 16:52:05', NULL);
INSERT INTO `base_nurse_patient` VALUES (95, 160, 123, '2025-04-22 09:53:43', NULL);
INSERT INTO `base_nurse_patient` VALUES (96, 161, 105, '2025-04-22 14:51:28', NULL);
INSERT INTO `base_nurse_patient` VALUES (97, 162, 105, '2025-04-22 14:56:32', NULL);

-- ----------------------------
-- Table structure for base_patient_info
-- ----------------------------
DROP TABLE IF EXISTS `base_patient_info`;
CREATE TABLE `base_patient_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '患者id',
  `user_id` int NOT NULL COMMENT 'user表id',
  `sex` tinyint(1) NOT NULL COMMENT '性别，1男，0女',
  `ethnic_group` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '民族',
  `age` date NOT NULL COMMENT '年龄',
  `self_care_level` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '患者自理水平',
  `education_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文化程度',
  `is_education` tinyint(1) NULL DEFAULT 0 COMMENT '是否宣教完成,1宣教完成，0未完成',
  `insurance_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '医保类型',
  `profession` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职业',
  `annual_income` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '家庭年收入',
  `marriage_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '婚姻状态',
  `caregiver` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '护理人',
  `family_relationships` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '家庭关系',
  `religious_status` tinyint NULL DEFAULT 1 COMMENT '宗教信仰 1：有，0无',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '家庭住址',
  `residency` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '居住情况',
  `province_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省标码',
  `city_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市标码',
  `district_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区标码',
  `create_user_id` int NOT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `last_update_id` int NOT NULL COMMENT '最后一次更新人id',
  `last_update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后一次修改时间',
  `version` int NULL DEFAULT NULL COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '以下为留白字段',
  `remark3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 92 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '患者表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of base_patient_info
-- ----------------------------
INSERT INTO `base_patient_info` VALUES (42, 109, 0, '1', '1990-07-16', '01', '本科', 0, '01', '销售', NULL, '未婚', '王霜', '本人', 0, '莲花街道108号', '独居', '120000', '120100', '120101', 109, '2024-07-16 16:55:44', 1, '2025-04-30 19:12:11', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (43, 110, 0, NULL, '2024-07-16', '', '本科', 0, '01', NULL, NULL, '未婚', '吴建强', '本人', 0, 'aaaa', '集居', '140000', '140100', '140105', 110, '2024-07-16 17:25:58', 110, '2025-04-30 19:12:11', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (44, 111, 0, NULL, '2024-08-30', '', '高中', 0, '03', NULL, NULL, '已婚', '陈忠凤', '本人', 1, '老场社区', '集居', '520000', '520500', '520525', 111, '2024-08-30 10:41:23', 111, '2024-08-30 10:41:22', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (54, 121, 0, NULL, '2024-08-30', '', '小学及以下', 0, '03', '其他', '01', '已婚', '黄昌明', '配偶', 1, '广安区', '集居', '510000', '511600', '511602', 121, '2024-08-30 11:02:02', 121, '2024-08-30 11:02:01', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (55, 125, 0, NULL, '2024-08-30', '', '本科', 0, '02', NULL, NULL, '已婚', '王真香', '本人', 1, '渭溪中学', '独居', '500000', '500100', '500117', 125, '2024-08-30 11:27:11', 125, '2024-08-30 11:27:10', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (59, 129, 0, NULL, '2024-08-30', '', '高中', 0, '02', NULL, NULL, '已婚', '熊伟', '本人', 0, '森岭居', '集居', '500000', '500100', '500112', 129, '2024-08-30 11:37:32', 129, '2024-08-30 11:37:31', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (63, 133, 0, NULL, '2024-08-30', '', '小学及以下', 0, '03', NULL, NULL, '已婚', '洪菊', '子女', 0, '狮滩镇新屋村', '集居', '500000', '500100', '500117', 133, '2024-08-30 11:50:14', 133, '2024-08-30 11:50:13', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (64, 134, 0, NULL, '2024-08-30', '', '高中', 0, '02', NULL, NULL, '已婚', '游访', '本人', 0, '龙石镇', '集居', '500000', '500100', '500117', 134, '2024-08-30 11:57:56', 134, '2024-08-30 11:57:56', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (65, 135, 0, NULL, '2024-08-30', '', '硕士', 0, '02', '其他', NULL, '已婚', '张岚', '配偶', 0, '苏州路常青藤A区', '集居', '520000', '520300', '520303', 135, '2024-08-30 12:07:44', 135, '2024-08-30 12:07:43', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (66, 136, 0, NULL, '2024-08-30', '', '高中', 0, '02', NULL, NULL, '未婚', '小莉', '本人', 0, '大黄路', '集居', '140000', '140600', '140624', 136, '2024-08-30 12:18:09', 136, '2024-08-30 12:18:09', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (67, 138, 0, NULL, '2025-02-08', '', '本科', 0, '02', '医院/医疗/护理', '03', '已婚', '王晓晓', '本人', 1, '两江春城', '集居', '500000', '500100', '500112', 138, '2025-02-08 11:30:56', 138, '2025-02-08 11:30:56', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (79, 150, 0, NULL, '2025-03-06', '', '本科', 0, '01', '其他', NULL, '未婚', '周德美', '子女', 0, '古路镇观峰村', '集居', '500000', '500200', '500238', 150, '2025-03-06 11:01:29', 150, '2025-03-06 11:01:28', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (80, 151, 0, NULL, '2025-03-06', '', '本科', 0, '02', NULL, NULL, '其他', '乔', '父母', 1, '回兴兴科一路170号城市港湾A区', '集居', '500000', '500100', '500112', 151, '2025-03-06 11:09:14', 151, '2025-03-06 11:09:14', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (81, 152, 0, NULL, '2025-03-06', '', '专科', 0, '03', '餐饮', NULL, '已婚', '王应开', '配偶', 0, '巫溪县古路镇观峰村', '独居', '500000', '500100', '500101', 152, '2025-03-06 11:15:41', 152, '2025-03-06 11:15:40', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (82, 153, 0, NULL, '2025-03-06', '', '本科', 0, '02', NULL, NULL, '已婚', '严于卿', '本人', 1, '重庆市渝北区天宫殿街道渝铁东苑', '集居', '500000', '500100', '500112', 153, '2025-03-06 12:27:49', 153, '2025-03-06 12:27:49', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (83, 154, 0, NULL, '2025-03-06', '', '专科', 0, '02', '其他', '01', '离异', '冯晓萍', '本人', 0, '江北区洋河花园', '独居', '500000', '500100', '500105', 154, '2025-03-06 15:35:10', 154, '2025-03-06 15:35:10', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (84, 155, 0, NULL, '2025-04-17', '', '初中', 0, '03', NULL, NULL, '已婚', '庞生友', '配偶', 0, '南山', '集居', '500000', '500100', '500108', 155, '2025-04-17 08:43:19', 155, '2025-04-17 08:43:19', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (85, 156, 0, '1', '2025-04-17', '02', '高中', 0, '02', '其他', '02', '已婚', '杨平', '配偶', 0, '双龙湖街道飞湖路', '集居', '500000', '500100', '500112', 156, '2025-04-17 08:53:16', 156, '2025-04-30 19:12:11', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (86, 157, 0, NULL, '2025-04-18', '', '初中', 0, '03', '其他', '01', '已婚', '郑洪伶', '本人', 0, '李溪镇', '集居', '500000', '500200', '500242', 157, '2025-04-18 12:55:25', 157, '2025-04-30 19:12:11', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (87, 158, 0, NULL, '2025-04-21', '', '初中', 0, '03', '其他', '01', '已婚', '赵小华', '本人', 0, '习水', '集居', '520000', '520300', '520330', 158, '2025-04-21 10:23:05', 158, '2025-04-21 10:23:05', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (88, 159, 0, NULL, '2025-04-21', '', '初中', 0, '02', '其他', '01', '已婚', '谢如径', '本人', 1, '石坪桥', '集居', '500000', '500100', '500107', 159, '2025-04-21 16:52:05', 159, '2025-04-21 16:52:05', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (89, 160, 0, NULL, '2025-04-22', '', '初中', 0, '02', '其他', NULL, '已婚', '王玉玲', '本人', 0, '南津街三江希望城4-5-3号', '集居', '500000', '500100', '500117', 160, '2025-04-22 09:53:43', 160, '2025-04-22 09:53:43', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (90, 161, 1, '1', '2025-04-22', '03', '初中', 0, '03', NULL, NULL, '已婚', '蒋小琴', '子女', 0, '大足区邮停镇利群村6组', '集居', '500000', '500100', '500111', 161, '2025-04-22 14:51:28', 161, '2025-04-22 14:51:28', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_patient_info` VALUES (91, 162, 0, NULL, '2025-04-22', '', '初中', 0, '02', '医院/医疗/护理', '01', '已婚', '陈梅', '父母', 0, '杨家坪', '独居', '500000', '500100', '500103', 162, '2025-04-22 14:56:32', 162, '2025-04-22 14:56:31', NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_relation
-- ----------------------------
DROP TABLE IF EXISTS `base_relation`;
CREATE TABLE `base_relation`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '患者和家属的关联表id',
  `dependents_id` int UNSIGNED NOT NULL COMMENT '家属id',
  `patient_id` int UNSIGNED NOT NULL COMMENT '患者id',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '患者和家属的关联表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of base_relation
-- ----------------------------

-- ----------------------------
-- Table structure for base_user_info
-- ----------------------------
DROP TABLE IF EXISTS `base_user_info`;
CREATE TABLE `base_user_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `openid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL COMMENT '微信id',
  `user_name` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '用户名',
  `hospital_id` int UNSIGNED NOT NULL COMMENT '医院id',
  `phone_number` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL DEFAULT '1' COMMENT '手机号',
  `password` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL COMMENT '加密密码',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user_id` int UNSIGNED NULL DEFAULT 0 COMMENT '创建者id',
  `last_update_user_id` int UNSIGNED NULL DEFAULT 0 COMMENT '更新人id',
  `last_update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `role` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '角色: 005000为用户，005111家属，005222 为护士',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态：0为禁用 ，1为启用',
  `version` int NULL DEFAULT 0 COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL COMMENT '留白1',
  `remark2` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL COMMENT '留白2',
  `remark3` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_bin NULL DEFAULT NULL COMMENT '留白3',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uniq_mobile`(`phone_number` ASC) USING BTREE,
  UNIQUE INDEX `uniq_openid`(`openid` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 165 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_520_ci COMMENT = '用户信息表\r\n' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of base_user_info
-- ----------------------------
INSERT INTO `base_user_info` VALUES (1, NULL, 'admin', 1, '15088889999', '516427e39610520f38f2ff1d13e511b20134d144274p86ad', '2024-01-25 21:07:28', 0, 1, '2026-05-14 14:01:33', '005888', 1, 1, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for chat_consultation_record
-- ----------------------------
DROP TABLE IF EXISTS `chat_consultation_record`;
CREATE TABLE `chat_consultation_record`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '问诊记录表id',
  `patient_id` int NOT NULL COMMENT '问诊患者id',
  `nurse_id` int NOT NULL COMMENT '处理护士id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '患者问诊内容',
  `nurse_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '护士问诊内容',
  `grade` int NULL DEFAULT NULL COMMENT '患者评级',
  `status` tinyint(1) NOT NULL DEFAULT 0 COMMENT '消息状态:1已回复,0未回复,',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `is_view` tinyint(1) NULL DEFAULT NULL COMMENT '是否查看',
  `version` int NULL DEFAULT 0 COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '问诊记录表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of chat_consultation_record
-- ----------------------------
INSERT INTO `chat_consultation_record` VALUES (4, 109, 106, '请问今天能来医院就诊吗？', '可以，请携带上相关证件。', NULL, 1, '2024-07-17 12:27:57', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (5, 109, 106, '陈护士，请问袋子可以十天内不更换吗？', '看请情况而定，如果袋子周边没有出现异样，可以继续使用。如果袋子周边出现红肿、遗漏等情况，一定要来医院更换。', NULL, 1, '2024-07-17 12:47:40', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (6, 109, 106, '今天程序运行正常，没有出现其他异常。', '好', NULL, 1, '2024-07-18 13:27:03', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (7, 109, 106, '陈护士，好久没有使用我们的小程序了！', '好', NULL, 1, '2024-08-15 17:24:29', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (8, 111, 106, '皮肤发红', '皮炎 ', NULL, 1, '2024-08-30 10:44:19', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (9, 121, 106, '造口脱垂', '消肿 手法还纳 造口底盘正确裁剪 预防远端肠管缺血坏死', NULL, 1, '2024-08-30 11:02:43', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (10, 121, 106, '右脚肿胀', '超声检查 警惕下肢深静脉血栓形成 加强活动 抬高双下肢', NULL, 1, '2024-08-30 11:04:56', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (11, 125, 106, '造口更换', '关注护花使者小程序 里面有一件式造口袋和两件式造口袋更换流程视频', NULL, 1, '2024-08-30 11:29:36', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (12, 129, 106, '造口袋使用', '关注护花使者视频号 里面有造口袋更换技巧视频', NULL, 1, '2024-08-30 11:38:35', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (13, 133, 106, '造口袋更换', '关注护花使者视频号 里面有更换造口袋的流程视频', NULL, 1, '2024-08-30 11:50:55', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (14, 134, 105, '你好', NULL, NULL, 0, '2024-08-30 11:58:33', NULL, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (15, 134, 105, '老是、渗透', '请到门诊308室就诊', NULL, 1, '2024-08-30 12:01:24', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (16, 135, 105, '造口密封好没？', '梁老师好，造口袋1/2或1/3释放', NULL, 1, '2024-08-30 12:09:04', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (17, 135, 105, '换造口袋口稍微小了一点，会影响排便吗', NULL, NULL, 0, '2024-09-05 09:14:24', NULL, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (18, 129, 106, '岀院3天，今天中午肛门流岀一些很浅的黄色悬水，自己没有感觉。请问这种情况是否正常，需要注意什么！', NULL, NULL, 0, '2024-09-05 16:31:56', NULL, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (19, 135, 105, '请问更换造口袋时，封闭胶怎么快速清理干净，有部门残留时是否对造口有影响？', NULL, NULL, 0, '2024-09-05 16:51:33', NULL, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (20, 109, 106, '陈护士，记得使用我们的小程序噢！', NULL, NULL, 0, '2024-09-17 14:59:32', NULL, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (21, 156, 123, '郭护士，你好', '不用担心，目前的情况，只需要观察即可。', NULL, 1, '2025-04-17 09:03:42', NULL, 1, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `chat_consultation_record` VALUES (22, 156, 123, '郭护士   你好', NULL, NULL, 0, '2025-04-21 19:17:38', NULL, 0, 0, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for data_dictionary
-- ----------------------------
DROP TABLE IF EXISTS `data_dictionary`;
CREATE TABLE `data_dictionary`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '数据字典项表id',
  `type_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典类型code(三位)，对应枚举类：DataDictionaryTypeEnum',
  `code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典项code(6位)',
  `desc` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `valid` tinyint(1) NULL DEFAULT 1 COMMENT '是否有效,1有效，0无效',
  `parent_id` int NULL DEFAULT NULL COMMENT '父id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 136 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '数据字典\r\n' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of data_dictionary
-- ----------------------------
INSERT INTO `data_dictionary` VALUES (1, '009', 'Nurse', '护士', 1, NULL);
INSERT INTO `data_dictionary` VALUES (2, '009', 'SeniorNurse', '护师', 1, NULL);
INSERT INTO `data_dictionary` VALUES (3, '009', 'NurseInCharge', '主管护师', 1, NULL);
INSERT INTO `data_dictionary` VALUES (4, '009', 'NurseDeputyDirector', '副主任护师', 1, NULL);
INSERT INTO `data_dictionary` VALUES (5, '009', 'NurseDirector', '主任护师', 1, NULL);
INSERT INTO `data_dictionary` VALUES (6, '005', '005888', '管理员', 1, NULL);
INSERT INTO `data_dictionary` VALUES (7, '005', '005111', '家属', 1, NULL);
INSERT INTO `data_dictionary` VALUES (8, '005', '005222', '护士', 1, NULL);
INSERT INTO `data_dictionary` VALUES (9, '005', '005333', '患者', 1, NULL);
INSERT INTO `data_dictionary` VALUES (10, '014', '1', '汉族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (11, '014', '2', '蒙古族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (12, '014', '3', '回族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (13, '014', '4', '藏族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (14, '014', '5', '维吾尔族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (15, '014', '6', '苗族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (16, '014', '7', '彝族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (17, '014', '8', '壮族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (18, '014', '9', '布依族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (19, '014', '10', '朝鲜族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (20, '014', '11', '满族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (21, '014', '12', '侗族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (22, '014', '13', '瑶族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (23, '014', '14', '白族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (24, '014', '15', '土家族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (25, '014', '16', '哈尼族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (26, '014', '17', '哈萨克族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (27, '014', '18', '傣族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (28, '014', '19', '黎族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (29, '014', '20', '傈僳族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (30, '014', '21', '佤族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (31, '014', '22', '畲族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (32, '014', '23', '高山族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (33, '014', '24', '拉祜族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (34, '014', '25', '水族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (35, '014', '26', '东乡族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (36, '014', '27', '纳西族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (37, '014', '28', '景颇族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (38, '014', '29', '柯尔克孜族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (39, '014', '30', '土族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (40, '014', '31', '达斡尔族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (41, '014', '32', '仫佬族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (42, '014', '33', '羌族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (43, '014', '34', '布朗族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (44, '014', '35', '撒拉族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (45, '014', '36', '毛难族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (46, '014', '37', '仡佬族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (47, '014', '38', '锡伯族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (48, '014', '39', '阿昌族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (49, '014', '40', '普米族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (50, '014', '41', '塔吉克族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (51, '014', '42', '怒族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (52, '014', '43', '乌孜别克族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (53, '014', '44', '俄罗斯族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (54, '014', '45', '鄂温克族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (55, '014', '46', '崩龙族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (56, '014', '47', '保安族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (57, '014', '48', '裕固族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (58, '014', '49', '京族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (59, '014', '50', '塔塔尔族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (60, '014', '51', '独龙族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (61, '014', '52', '鄂伦春族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (62, '014', '53', '赫哲族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (63, '014', '54', '门巴族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (64, '014', '55', '珞巴族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (65, '014', '56', '基诺族', 1, NULL);
INSERT INTO `data_dictionary` VALUES (66, '015', '01', '完全', 1, NULL);
INSERT INTO `data_dictionary` VALUES (67, '015', '02', '部分', 1, NULL);
INSERT INTO `data_dictionary` VALUES (68, '015', '03', '无需依赖', 1, NULL);
INSERT INTO `data_dictionary` VALUES (69, '016', '01', '自费', 1, NULL);
INSERT INTO `data_dictionary` VALUES (70, '016', '02', '职工医保', 1, NULL);
INSERT INTO `data_dictionary` VALUES (71, '016', '03', '居民医保', 1, NULL);
INSERT INTO `data_dictionary` VALUES (72, '016', '03', '新农合', 1, NULL);
INSERT INTO `data_dictionary` VALUES (73, '017', '01', '年收入3万—8万', 1, NULL);
INSERT INTO `data_dictionary` VALUES (74, '017', '02', '年收入8万—20万', 1, NULL);
INSERT INTO `data_dictionary` VALUES (75, '017', '03', '年收入20万—50万及其以上', 1, NULL);
INSERT INTO `data_dictionary` VALUES (76, '011', '01', '轻度', 1, NULL);
INSERT INTO `data_dictionary` VALUES (77, '011', '02', '重度', 1, NULL);
INSERT INTO `data_dictionary` VALUES (78, '012', '01', '急诊手术', 1, NULL);
INSERT INTO `data_dictionary` VALUES (79, '012', '02', '择期手术', 1, NULL);
INSERT INTO `data_dictionary` VALUES (80, '013', '01', '临时性', 1, NULL);
INSERT INTO `data_dictionary` VALUES (81, '013', '02', '永久性', 1, NULL);
INSERT INTO `data_dictionary` VALUES (124, '018', '01', '泌尿造口', 1, NULL);
INSERT INTO `data_dictionary` VALUES (125, '018', '02', '空肠造口', 1, NULL);
INSERT INTO `data_dictionary` VALUES (126, '018', '03', '回肠造口', 1, NULL);
INSERT INTO `data_dictionary` VALUES (127, '018', '04', '结肠造口', 1, NULL);
INSERT INTO `data_dictionary` VALUES (128, '019', '10_6', '第1次宣教开始时', 1, NULL);
INSERT INTO `data_dictionary` VALUES (129, '019', '10_30', '第1次宣教开始时间与当前时间差值', 1, NULL);
INSERT INTO `data_dictionary` VALUES (130, '019', '11_36', '第1次宣教结束时间与当前时间差值(天)', 1, NULL);
INSERT INTO `data_dictionary` VALUES (131, '019', '20_90', '第2次宣教开始时间与当前时间差值(天)', 1, NULL);
INSERT INTO `data_dictionary` VALUES (132, '019', '21_96', '第2次宣教结束时间与当前时间差值(天)', 1, NULL);
INSERT INTO `data_dictionary` VALUES (133, '019', '00_-1', '第0次宣教（患者注册）与当前时间差（天）', 1, NULL);
INSERT INTO `data_dictionary` VALUES (134, '019', '01_5', '第0次宣教（患者注册）与当前时间差（天）', 1, NULL);
INSERT INTO `data_dictionary` VALUES (135, '099', 'HospitalIntroduce', '<p style=\"text-indent:2em;\">重庆医科大学附属第一医院胃肠外科创建于1957年，2000年由重庆市卫生局批准成立重庆市胃肠外科疾病治疗中心；2012年普外科（含胃肠外科）成为国家临床重点专科；2013年成为重庆市普通外科（含肝胰小肠移植）医疗质量控制中心；同年，由国家卫生计生委正式授予“重庆市微创外科手术培训基地”。2019年，重庆市胃肠外科联盟成立，重医一院胃肠外科担任重庆市胃肠外科联盟理事长单位。科室是重庆市抗癌协会理事长、重庆医院协会外科专委会主任委员、重庆市抗癌协会胃癌主任委员、胃肠间质瘤主任委员单位。科室现有三个病区，开放床位210张，年手术台次2000余台，现有医生37人，其中教授13人，副教授9人，博士学位获得者23人。</p><p style=\"text-indent:2em;\">本程序护花使者，由重庆医科大学附属第一医院胃肠外科主导研发，旨在为造口患者建立（入院-术前-术后-出院前-出院后居家护理及门诊）全程化管理小程序，目的是为提高造口患者自护能力和生存存质量，最终造福于造口患者。</p>', 1, NULL);

-- ----------------------------
-- Table structure for default_sheet
-- ----------------------------
DROP TABLE IF EXISTS `default_sheet`;
CREATE TABLE `default_sheet`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '患者创建完成后需要填写的问卷id',
  `template_id` bigint NOT NULL COMMENT '问卷id',
  `user_id` int NOT NULL COMMENT '创建者【管理员】id',
  `status` tinyint(1) NOT NULL DEFAULT 0 COMMENT '发放状态：1启用，0禁用',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci COMMENT = '患者创建完成后需要填写的问卷' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of default_sheet
-- ----------------------------

-- ----------------------------
-- Table structure for essay_collection
-- ----------------------------
DROP TABLE IF EXISTS `essay_collection`;
CREATE TABLE `essay_collection`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `type_id` int NOT NULL COMMENT '收藏id',
  `user_id` int NOT NULL,
  `status` int NOT NULL COMMENT '状态： 0 为删除 ， 1为启用 ',
  `logic_delete` tinyint NULL DEFAULT NULL,
  `delete_time` datetime NOT NULL,
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `remark` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  `remark2` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_520_ci COMMENT = '护理文章收藏\r\n' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of essay_collection
-- ----------------------------

-- ----------------------------
-- Table structure for essay_knowledge_push
-- ----------------------------
DROP TABLE IF EXISTS `essay_knowledge_push`;
CREATE TABLE `essay_knowledge_push`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '知识推送表',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标题',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '推送内容',
  `publisher_id` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '发布者id',
  `reading` int NULL DEFAULT 0 COMMENT '阅读量',
  `attention` int NULL DEFAULT 0 COMMENT '关注度',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  `fileurl` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '000001' COMMENT '发布状态：000001审核中,000002审核通过,000003审核失败',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '知识推送' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of essay_knowledge_push
-- ----------------------------
INSERT INTO `essay_knowledge_push` VALUES (2, '造口袋正确佩戴的方法和技巧：揭除﹣检查﹣戴', '<p>【揭除】一手固定造口底盘周围的皮肤，另一手由上向下撕离已用造口袋。</p><p>【检查】造口底盘黏胶情况，造口粘膜及周围皮肤，如底盘有浸渍，应查找原因并缩短更换时间。</p><p>【戴】四步曲：</p><ul><li>第一步：清洁：无酒精的湿纸巾或盐水纱布由外向内的清洗造口。</li><li>第二步：测量：使用造口尺测量造口根部的半径大小、形状，形状为椭圆的需测量长 mm ×宽 mm 。</li><li>第三步：剪裁：建议使用造口弯剪，剪裁尺寸大于测量尺寸1~2mm，如实际测量为35mm，需剪裁36m~37mm。剪裁后，用手指指腹，磨圆剪裁后留下的毛刺。注意：一件式造口袋剪裁时需避免剪破造口袋。</li><li>第四步：粘贴：将造口底盘揭去衬纸，黏贴于造口处。角度：平卧位时黏贴可与髋关节成90度角或45度角，站立时可与髋关节成45度角或者垂直，由下而上将造口底盘贴合皮肤。封口时，需将造口袋内进去少量气体，以免造口袋与造口粘膜吸附。封口小夹子向上绕行，两边向上折回，避免剐蹭皮肤。最后，将双手搓热，用手轻轻按压造口底盘10分钟，加固底盘粘贴。</li></ul>', '1', 37, 0, '2024-07-17 12:15:41', NULL, '2024-07-17 12:15:44', 0, 'upload/1a00cf71f72b403c99aa092012510f75.jpg', '000002');
INSERT INTO `essay_knowledge_push` VALUES (3, '患者的皮肤护理', '<p>	预防是造口周皮肤护理成功的重要环节。您可以为造口患者提供有用的皮肤护理建议，帮助其预防造口周围皮肤问题。</p><p>	&nbsp;</p><p>	造口周围皮肤损伤的常见原因：</p><p>	<strong>泄漏</strong>：健康的皮肤暴露在造口底盘下的粪便或尿液可能会很快被破坏。</p><p>	<strong>压力</strong>：腰带和一些衣服可能会对造口区域造成压力。</p><p>	<strong>造口尺寸</strong>：确保造口底盘按需剪裁，应始终紧密贴合造口（大 1-2mm）以防止泄漏。</p><p>	<strong>皮肤褶皱或褶皱</strong>：可能妨碍造口底盘牢固地粘附在腹部，并导致泄漏。如果为齐平或内陷造口，则可能需要不同形状的产品。</p><p>	<strong>皮肤拉扯或摩擦</strong>：过快地去除造口底盘可能会拉扯最顶层的皮肤。这种情况发生得越频繁，皮肤就越容易受到刺激。</p><p>	<strong>造口袋系统</strong>：如果皮肤发红或受刺激部位与造口底盘形状相同，则说明您可能已经过敏或敏感了。</p><p>	&nbsp;</p><p>	给患者的建议 造口周皮肤护理常规：</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;定期更换造口袋。</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;从上到下轻轻地去除造口底盘 –使用粘胶剥离剂可能会有所帮助。</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;用浸有温水的湿巾清洁造口周围的皮肤。</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;使用无油无残留的肥皂。</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;彻底擦干皮肤后再使用新的造口袋。</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;每次更换造口底盘时都要检查皮肤。</p><p>	·&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;如果需要，使用造口皮肤保护剂。</p><p>	一般而言，健康的造口周皮肤应与身体其他部位的皮肤相同。通常，移除造口底盘后，患者会发现粘胶部位有些发红。这是正常的。但如果红肿没有消失，则可能是造口周围皮肤出现问题的迹象。不适是造口周围皮肤不健康的另一个迹象。</p><p>	<strong>记住</strong>：造口周皮肤接触不需要太多时间或大量排泄物即会损坏。损坏并不总是那么容易被发现。因此，您应该让患者知道造口周围皮肤的重要性，这样，他们就会知道警告信号以及如何管理皮肤问题。确保您的患者获得所需的支持、信息和资源。</p>', '1', 23, 0, '2024-07-17 12:16:20', NULL, '2024-07-17 12:16:22', 0, 'upload/a8b405adc29c4f9cabceff9f43062c05.png', '000002');
INSERT INTO `essay_knowledge_push` VALUES (4, '肠造口患者须知-分类及护理', '<p>一、肠造口的分类</p><p><strong>1、回肠造口</strong></p><p>一般位于右下腹，是末端回肠在腹壁的开口，突出腹壁约1.5~ 2.5cm， 直径约2~ 2.5cm，排泄物为流质状的小肠内容物，富含消化酶，对造口周围的皮肤具有一定的刺激性。</p><p><strong>2、结肠造口</strong></p><p>一般分为位于上腹部的横结肠造口；还有位于左下腹部的降结肠或乙状结肠造口,突出腹壁约1~1.5cm，直径约3~5cm，排出的粪便通常是成型的。</p><p>二、永久造口和临时造口</p><p><strong>1、永久性造口</strong></p><p>当患者罹患结肠或直肠末端或肛门的某些疾病的时候，我们必须切除您的部分结肠、直肠，甚至全部肛门。此时需要建立永久性人工肛门(即永久性肠造口)。</p><p>该人工造口可以为大便提供一个“出路”。可惜的是：将来没有机会重建您肠道的连续性了(即恢复“经肛门排便”)，造口用于替代您原来的肛门做肠道内容物的输出。</p><p><strong>2、“临时性造口”</strong></p><p>临时性肠造口是相对于永久性造口而言的。它是由于您各种肠道疾病的原因，不得不临时行肠造口术，大便暂时经由腹壁的人工造口排出。经过一段时间，在认真评估您远端的肠道功能后，我们再通过手术把“临时的造口”回纳回腹腔内部，重建您大肠与肛门的连续性，恢复您经原肛门排便。</p><p>三、造口护理须知</p><p>肠造口是胃肠手术后常见的情况，正确的护理能提高患者的生活质量，降低造口并发症的发生。造口的护理，大多数时间是在院外完成的，除了造口门诊的随访指导以外，自我的造口护理显得尤为重要。</p><p><strong>1、 如何清洗造口及其周围皮肤?</strong></p><p>用纱布、卫生纸、湿纸巾、棉球均可，沾取温水进行擦拭，由内向外擦，再彻底擦干。不需要用碱性肥皂或任何消毒剂，它们会使皮肤干燥，容易损伤，而且会影响粘胶的粘贴力。</p><p>（更换造口操作视频及详细步骤：<a href=\"http://mp.weixin.qq.com/s?__biz=MzIwMDI0NjI2MA==&amp;mid=2649397044&amp;idx=1&amp;sn=4d762fd744ab315454338627c8c50ee4&amp;chksm=8e9e21afb9e9a8b9f8ee27b95307a8197bee757e07ce2c41d7a9b448a602d6b016989db92185&amp;scene=21#wechat_redirect\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(87, 107, 149);\">美小护教您如何正确更换造口袋？</a>）</p><p><strong>2、&nbsp;造口护理过程中常见问题及解答</strong></p><p><strong>（1）周围皮肤红肿</strong></p><p><img src=\"https://www.znhospital.cn/Uploads/Picture/2023/02/02/u63db2211c4721.png\" alt=\"from clipboard\" width=\"297\"></p><p>①大便长时间浸渍、刺激皮肤引起刺激性皮炎，又称粪水性皮炎。在粘贴造口袋时，底盘裁剪一定要大小合适，如裁剪过大，造口与底盘之间会存留粪便，对皮肤造成刺激，如裁剪过小会摩擦肠粘膜甚至引起出血。故最佳裁剪尺寸是底盘裁剪比造口大1-2mm即可。</p><p>②频繁更换造口袋，或强行剥离造口袋所致。应动作轻柔慢慢剥离粘胶，避免频繁更换造口产品。一般两件式造口底盘使用时间为5~7天，一件式使用时间1~3天。</p><p>③造口周围体毛过密,或多汗造成毛囊炎或湿疹。应在粘贴之前将体毛剔除。</p><p>④皮肤对粘胶成分过敏造成过敏性皮炎,可选用抗过敏药膏涂抹，同时更换造口袋种类或使用皮肤保护膜，但要注意粘贴新的造口袋之前要将抗过敏药膏擦干净，否则会影响造口袋的粘贴。</p><p><strong style=\"color: rgb(34, 34, 34);\">（2）造口表面出血</strong></p><p><img src=\"https://www.znhospital.cn/Uploads/Picture/2023/02/02/u63db2221516b5.png\" alt=\"from clipboard\" width=\"296\"></p><p>造口粘膜有丰富的毛细血管，在更换造口袋或清洁造口时，有时会使血管受损造成少量渗血，只需要用清洁纸巾或棉球稍加压迫止血即可。但渗血不断或颜色不正常,或有血从造口内部流出则应看医生或至造口门诊咨询。</p><p><strong>（3）造口周围皮肤鼓起</strong></p><p>&nbsp;造口手术后，因腹部肌肉薄弱或持续性腹压增加可能会导致造口部位的腹部膨出，医学称为“造口疝”。轻度造口疝可使用两件式造口袋并配合腹带，缓解腹部压力。重度造口疝选用一件式造口袋，以增加粘胶的牢固性。同时请咨询造口门诊或手术医生。在日常生活中避免腹压增加的动作，如提重物、持续性咳嗽等。</p><p><strong>（4）造口越来越突出</strong></p><p><img src=\"https://www.znhospital.cn/Uploads/Picture/2023/02/02/u63db2231c6d2d.png\" alt=\"from clipboard\" width=\"300\"></p><p>由于腹压增加、肠管固定等多种原因，腹部肌肉软弱，导致肠管由造口内向外翻出，造口突出增长，称作“造口脱垂”。轻度脱垂可不必处理或用手推回腹内，重度脱垂可引起水肿、出血、溃疡甚至肠扭转等不良后果，如脱垂严重请咨询造口门诊或手术医生。</p><p><strong>（5）如何选择适合自己的造口袋?</strong></p><p><img src=\"https://www.znhospital.cn/Uploads/Picture/2023/02/02/u63db2240e2dd2.png\" alt=\"from clipboard\"></p><p><span style=\"color: rgb(34, 34, 34);\">目前，市场上出售的造口袋一般分为两大类，一类叫做一件式造口袋，另一类叫做两件式造口袋。两类造口袋又细分为开口式和封口式造口袋、透明和不透明造口袋、带活性炭片造口袋和不带碳片造口袋。如果患者造口大小适宜，周围的皮肤完整平坦，那么无论哪种造口袋您都可以选择。如果是横结肠的造口可能要选择造口底盘直径稍大的造口袋。患者可以根据自己的皮肤情况、经济情况、不同的生活环境、使用是否方便等综合考虑，选择一款或几款适合自己的造口袋。造口袋的保存以室内保存为宜，避免阳光直射。</span></p><p>四、造口患者日常生活须知</p><p>1、保护好造口周围皮肤，造口周围皮肤受大便的刺激会出现红肿、疼痛甚至溃疡。因此应保持其清洁和干爽，一旦出现溃疡，应根据皮肤状况选择皮肤护理用品，如保护膜、保护粉等。&nbsp;</p><p>2、应经常检查造口袋粘贴是否牢靠，特别是外出上、下班、运动、入睡前应排空造口袋，避免袋内容物在活动、翻身时外溢。平时应随身携带备用袋，特别是大便稀薄时。&nbsp;</p><p>3、&nbsp;衣服应以柔软、 宽松、舒适为原则，腰带不宜过紧，不要压迫造口处。&nbsp;</p><p>4、洗澡对造口粘膜无损伤，水也不会从造口进入体内，无论淋浴还是盆浴都无需盖住造口。如洗澡时，用造口袋覆盖造口，建议洗澡后更换新的造口袋。游泳时可以在造口处使用迷你袋或造口栓，女性患者以一件式连体泳衣为宜。&nbsp;</p><p>5、肠造口者不能像正常人一样完全控制排便过程，所以饮食问题也是造口人最关心的问题。有人认为限制饮食的摄入可以减少排泄量，以减少造口带来的不便，但这样往往会导致更多的问题产生。如：癌症患者手术后过分的限制饮食会令身体的恢复减慢，使机体处于不良的状态影响伤口的愈合。其实肠造口手术不会对食物的消化吸收有影响，饮食不需要做特别改变，均衡饮食即可。&nbsp;</p><p>1)肠造口术后初期饮食的注意事项：肠造口手术后，当造口有排气、排便，医生检查确认肠道功能怖复时饮食就可以开始恢复，由流质-半流质-普食逐渐过渡。&nbsp;</p><p>2)康复期饮食注意事项：进入康复期，造口者饮食原则随患者需要而进食,无忌口，但要定量进食,防止暴饮暴食。 同时注意以下几点:</p><p>①少进食易产气的食物，如豆类、卷心菜、韭菜、豌豆、洋葱、碳酸饮料、啤酒等。某些行为如嚼口香糖、吸烟、进食时说话也能使肠道内气体增加。因此，在进食时应细嚼慢咽。</p><p>②少进食易产生异味的食物，如玉米、洋葱、大蒜、蒜头、芦笋、香辛类的调味品等。</p><p>③避免进食容易引起便秘或腹泻的食物。</p><p>④进食粗纤维食物应适量。</p><p>⑤回肠造口者应注意平时多饮水，多吃富含维生素C的食物和新鲜蔬菜，以防维生素C的缺乏。&nbsp;</p><p>总之，造口者平时应加强自我观察，掌握个人饮食规律。只需要在平时生活中稍加注意，即可享受与一般人相同的生活品质。&nbsp;</p><p>6、 造口手术后，只要精力允许,仍然可以参加工作，造口本身不会影响工作。但应避免经常提举重物，以免引起造口疝的发生。&nbsp;</p><p>7、待身体完全康复后，可以适当参加不剧烈的体育活动，如桌球、保龄球、自行车、慢跑及旅行等。但剧烈活动应避免，在活动时注意避免造口受到损伤。如：外出旅行，记得带足够的造口护理用品，并随身携带，方便更换。</p><p><br></p>', '1', 22, 0, '2024-07-17 15:17:42', NULL, '2024-07-17 17:34:30', 0, 'upload/3d76f0bfc45d4c3198c0dc072348d5f6.jpg', '000002');
INSERT INTO `essay_knowledge_push` VALUES (5, '造口人士的饮食禁忌', '<video class=\"ql-video\" controls=\"controls\" controlslist=\"nofullscreen\" type=\"video/mp4\" style=\"object-fit:fill;width: 100%;\" preload=\"auto\" playsinline=\"true\" x-webkit-airplay=\"allow\" x5-video-orientation=\"portraint\" x5-playsinline=\"true\" x5-video-player-fullscreen=\"true\" src=\"https://cqhz.site/upload/4920ac7b50f3429babf0b8fad4012ee3.mp4\"></video><p><br></p><p class=\"ql-align-justify\">对于带有造口的患者，他饮食方面应该注意以下问题：</p><p class=\"ql-align-justify\">第一，尽量少吃容易产气的食物，包括豆类、汽水。</p><p class=\"ql-align-justify\">第二，应该少吃带有异味的食物，比如洋葱、大蒜、韭菜、大葱等等。</p><p class=\"ql-align-justify\">第三，应该尽量避免容易引起腹泻这样的食物，包括辣椒、冷饮等等。</p><p class=\"ql-align-justify\">第四，进食粗纤维的食物应该适量，粗纤维的食物，包括芹菜、菠菜，还有红薯等等，量一定要掌握好，适度。</p><p class=\"ql-align-justify\">第五，应该尽量避免进食容易引起便秘的食物，比如坚果类，比如粽子、年糕或者是油炸的食物。</p><p class=\"ql-align-justify\">还有一条，进食的时候应该注意要细嚼慢咽，切勿狼吞虎咽的进食，这样容易把大量的气体吞入进去，造成特别多的排气。</p><p><br></p>', '1', 37, 0, '2024-07-17 17:34:21', NULL, '2024-07-17 17:34:28', 0, 'upload/47a2587b32ea492eb157a7b8fe35e851.png', '000002');

-- ----------------------------
-- Table structure for five_sheets
-- ----------------------------
DROP TABLE IF EXISTS `five_sheets`;
CREATE TABLE `five_sheets`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `template_id` bigint NOT NULL COMMENT '问卷模板id',
  `nurse_id` int NOT NULL COMMENT '护士id',
  `release_order` int NOT NULL COMMENT '发布顺序',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 54 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci COMMENT = '护士选中的自动生成的5条记录' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of five_sheets
-- ----------------------------
INSERT INTO `five_sheets` VALUES (27, 1905137081819201536, 122, 0);
INSERT INTO `five_sheets` VALUES (28, 1905137081819201536, 107, 0);
INSERT INTO `five_sheets` VALUES (29, 1905137081819201536, 105, 0);
INSERT INTO `five_sheets` VALUES (30, 1905137081819201536, 106, 0);
INSERT INTO `five_sheets` VALUES (31, 1905137081819201536, 163, 0);
INSERT INTO `five_sheets` VALUES (32, 1905137081819201536, 137, 0);
INSERT INTO `five_sheets` VALUES (33, 1905137081819201536, 164, 0);
INSERT INTO `five_sheets` VALUES (34, 1905137081819201536, 124, 0);
INSERT INTO `five_sheets` VALUES (35, 1905137081819201536, 123, 0);
INSERT INTO `five_sheets` VALUES (36, 1905098763479941120, 122, 1);
INSERT INTO `five_sheets` VALUES (37, 1905098763479941120, 107, 1);
INSERT INTO `five_sheets` VALUES (38, 1905098763479941120, 105, 1);
INSERT INTO `five_sheets` VALUES (39, 1905098763479941120, 106, 1);
INSERT INTO `five_sheets` VALUES (40, 1905098763479941120, 163, 1);
INSERT INTO `five_sheets` VALUES (41, 1905098763479941120, 137, 1);
INSERT INTO `five_sheets` VALUES (42, 1905098763479941120, 164, 1);
INSERT INTO `five_sheets` VALUES (43, 1905098763479941120, 124, 1);
INSERT INTO `five_sheets` VALUES (44, 1905098763479941120, 123, 1);
INSERT INTO `five_sheets` VALUES (45, 1905085146785251328, 122, 2);
INSERT INTO `five_sheets` VALUES (46, 1905085146785251328, 107, 2);
INSERT INTO `five_sheets` VALUES (47, 1905085146785251328, 105, 2);
INSERT INTO `five_sheets` VALUES (48, 1905085146785251328, 106, 2);
INSERT INTO `five_sheets` VALUES (49, 1905085146785251328, 163, 2);
INSERT INTO `five_sheets` VALUES (50, 1905085146785251328, 137, 2);
INSERT INTO `five_sheets` VALUES (51, 1905085146785251328, 164, 2);
INSERT INTO `five_sheets` VALUES (52, 1905085146785251328, 124, 2);
INSERT INTO `five_sheets` VALUES (53, 1905085146785251328, 123, 2);

-- ----------------------------
-- Table structure for image_resource
-- ----------------------------
DROP TABLE IF EXISTS `image_resource`;
CREATE TABLE `image_resource`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `file_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片访问路径',
  `source_id` int NOT NULL COMMENT '源id',
  `file_id` bigint NULL DEFAULT NULL COMMENT '图片id',
  `image_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '图片类型',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 238 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '图片资源' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of image_resource
-- ----------------------------
INSERT INTO `image_resource` VALUES (1, 'upload/header1.jpg', 1, 9001, '009001', '2024-07-16 12:07:17', '2024-07-15 13:10:24');
INSERT INTO `image_resource` VALUES (150, 'upload/b234e0f8e48f4e75a9fe14e8bef34430.jpg', 105, 9001, '009001', '2024-07-16 12:48:30', '2024-07-16 12:48:30');
INSERT INTO `image_resource` VALUES (152, 'upload/4c06c88b14764a1583828749051196ec.jpg', 107, 9001, '009001', '2024-07-16 12:53:33', '2024-07-16 12:53:33');
INSERT INTO `image_resource` VALUES (154, 'upload/NurseQrCode51c2e0f53ecd4d11a8bef17ab10dd2cf.png', 105, 1813079569176068096, '009002', '2024-07-16 13:13:49', '2024-07-16 13:13:49');
INSERT INTO `image_resource` VALUES (155, 'upload/NurseQrCode0d76c574d72e47518449686bb4f71052.png', 106, 1813079699216269312, '009002', '2024-07-16 13:14:20', '2024-07-16 13:14:20');
INSERT INTO `image_resource` VALUES (156, 'upload/NurseQrCodecb0c55d2101241deb4ee0e583b6ccc32.png', 107, 1813079880087240704, '009002', '2024-07-16 13:15:03', '2024-07-16 13:15:03');
INSERT INTO `image_resource` VALUES (157, 'upload/NurseQrCode92d73e88032f4776b4979d29deaf96d8.png', 108, 1813080186112049152, '009002', '2024-07-16 13:16:16', '2024-07-16 13:16:16');
INSERT INTO `image_resource` VALUES (158, 'upload/90fe2e3604a94acc9ed69aea5981093f.jpg', 106, 9001, '009001', '2024-07-16 16:50:58', '2024-07-16 16:37:53');
INSERT INTO `image_resource` VALUES (160, NULL, 110, NULL, '009001', '2024-07-16 17:25:58', '2024-07-16 17:25:58');
INSERT INTO `image_resource` VALUES (163, 'upload/97a41a7e2c20468ea76f3bd72683278b.jpg', 1, 1813430398575837184, '009007', '2024-07-17 12:27:57', '2024-07-17 12:27:57');
INSERT INTO `image_resource` VALUES (164, 'upload/449d05d0ace7415398de8562af52b382.jpg', 109, 1813430533867307008, '009001', '2024-07-17 12:28:25', '2024-07-17 12:28:25');
INSERT INTO `image_resource` VALUES (165, 'upload/d90d69b0c18e4f75a6bbdbd39caf00c8.jpg', 5, 1813435371229413376, '009007', '2024-07-17 12:47:40', '2024-07-17 12:47:40');
INSERT INTO `image_resource` VALUES (166, 'upload/cdb63894ae7a4cb1b6084bf961869a04.jpg', 5, 1813481561727827968, '009008', '2024-07-17 15:51:12', '2024-07-17 15:51:12');
INSERT INTO `image_resource` VALUES (167, 'upload/1a66eaae76124249a9a5ebd73b261d8f.jpg', 108, 1813486625624293376, '009001', '2024-07-17 16:11:19', '2024-07-17 16:11:19');
INSERT INTO `image_resource` VALUES (168, 'upload/b800a10f16204da38afd7c42887fb879.jpg', 6, 1813807669962735616, '009007', '2024-07-18 13:27:03', '2024-07-18 13:27:03');
INSERT INTO `image_resource` VALUES (169, 'upload/c1d07d74a9c94b6fbdb5a29f24cf5b7b.jpg', 7, 1824014279611908096, '009007', '2024-08-15 17:24:29', '2024-08-15 17:24:29');
INSERT INTO `image_resource` VALUES (170, NULL, 111, NULL, '009001', '2024-08-30 10:41:22', '2024-08-30 10:41:22');
INSERT INTO `image_resource` VALUES (171, 'upload/3dfe539997784045bf8da30139dd36f8.jpg', 8, 1829349382739329024, '009007', '2024-08-30 10:44:19', '2024-08-30 10:44:19');
INSERT INTO `image_resource` VALUES (181, NULL, 121, NULL, '009001', '2024-08-30 11:02:01', '2024-08-30 11:02:01');
INSERT INTO `image_resource` VALUES (182, 'upload/5384498a65f34ee480733d5620b25c53.jpg', 9, 1829354022759432192, '009007', '2024-08-30 11:02:43', '2024-08-30 11:02:43');
INSERT INTO `image_resource` VALUES (183, 'upload/2c3c5ee224294473b4397efee2ba0080.jpg', 10, 1829354491309326336, '009007', '2024-08-30 11:04:56', '2024-08-30 11:04:56');
INSERT INTO `image_resource` VALUES (184, 'upload/d0f86d461e8b46198d5a9e441f40a194.jpg', 122, 9001, '009001', '2024-08-30 11:14:37', '2024-08-30 11:14:37');
INSERT INTO `image_resource` VALUES (185, 'upload/11a7f57f1341465e9cfed26d6672c7bb.jpg', 123, 9001, '009001', '2024-08-30 11:15:38', '2024-08-30 11:15:38');
INSERT INTO `image_resource` VALUES (186, 'upload/04231894e116427da8294f36a81293bf.jpg', 124, 9001, '009001', '2024-08-30 11:16:15', '2024-08-30 11:16:15');
INSERT INTO `image_resource` VALUES (187, 'upload/NurseQrCode61013d3ec2a24709a813c49458c2a604.png', 122, 1829358541828390912, '009002', '2024-08-30 11:20:38', '2024-08-30 11:20:38');
INSERT INTO `image_resource` VALUES (188, 'upload/NurseQrCode68b15728a8454d04838e5533fbf38e3d.png', 124, 1829358725425659904, '009002', '2024-08-30 11:21:22', '2024-08-30 11:21:22');
INSERT INTO `image_resource` VALUES (189, 'upload/NurseQrCode2cbd19ff2e3d4a509fe8b7ce48dfa23f.png', 123, 1829358844946546688, '009002', '2024-08-30 11:21:51', '2024-08-30 11:21:51');
INSERT INTO `image_resource` VALUES (190, NULL, 125, NULL, '009001', '2024-08-30 11:27:10', '2024-08-30 11:27:10');
INSERT INTO `image_resource` VALUES (191, 'upload/c775887b3b8e42dbbf8ef3d5e00f11a8.jpg', 11, 1829360722203770880, '009007', '2024-08-30 11:29:36', '2024-08-30 11:29:36');
INSERT INTO `image_resource` VALUES (195, NULL, 129, NULL, '009001', '2024-08-30 11:37:31', '2024-08-30 11:37:31');
INSERT INTO `image_resource` VALUES (196, 'upload/703a2a92f34941bd89c88d183dfd7fd9.jpg', 12, 1829363028685094912, '009007', '2024-08-30 11:38:35', '2024-08-30 11:38:35');
INSERT INTO `image_resource` VALUES (200, NULL, 133, NULL, '009001', '2024-08-30 11:50:13', '2024-08-30 11:50:13');
INSERT INTO `image_resource` VALUES (201, NULL, 134, NULL, '009001', '2024-08-30 11:57:56', '2024-08-30 11:57:56');
INSERT INTO `image_resource` VALUES (202, 'upload/aef14f2d22d54539a9d2e09dbff05c58.jpg', 15, 1829368763686977536, '009007', '2024-08-30 12:01:24', '2024-08-30 12:01:24');
INSERT INTO `image_resource` VALUES (203, NULL, 135, NULL, '009001', '2024-08-30 12:07:43', '2024-08-30 12:07:43');
INSERT INTO `image_resource` VALUES (204, 'upload/e3d240863bf6491b80209f1d04beba86.jpg', 16, 1829370715825111040, '009007', '2024-08-30 12:09:04', '2024-08-30 12:09:04');
INSERT INTO `image_resource` VALUES (205, NULL, 136, NULL, '009001', '2024-08-30 12:18:09', '2024-08-30 12:18:09');
INSERT INTO `image_resource` VALUES (206, 'upload/NurseQrCode09933986740a431f9d2e1a0d7347d0bb.png', 137, 1829417702767329280, '009002', '2024-08-30 15:15:43', '2024-08-30 15:15:43');
INSERT INTO `image_resource` VALUES (207, 'upload/ad43e8506acb4a4ea00448e8b8eaccaf.jpg', 137, 9001, '009001', '2024-08-30 15:20:30', '2024-08-30 15:20:30');
INSERT INTO `image_resource` VALUES (208, NULL, 138, NULL, '009001', '2025-02-08 11:30:56', '2025-02-08 11:30:56');
INSERT INTO `image_resource` VALUES (220, NULL, 150, NULL, '009001', '2025-03-06 11:01:28', '2025-03-06 11:01:28');
INSERT INTO `image_resource` VALUES (221, NULL, 151, NULL, '009001', '2025-03-06 11:09:14', '2025-03-06 11:09:14');
INSERT INTO `image_resource` VALUES (222, NULL, 152, NULL, '009001', '2025-03-06 11:15:40', '2025-03-06 11:15:40');
INSERT INTO `image_resource` VALUES (223, NULL, 153, NULL, '009001', '2025-03-06 12:27:49', '2025-03-06 12:27:49');
INSERT INTO `image_resource` VALUES (224, NULL, 154, NULL, '009001', '2025-03-06 15:35:10', '2025-03-06 15:35:10');
INSERT INTO `image_resource` VALUES (225, NULL, 155, NULL, '009001', '2025-04-17 08:43:19', '2025-04-17 08:43:19');
INSERT INTO `image_resource` VALUES (226, NULL, 156, NULL, '009001', '2025-04-17 08:53:16', '2025-04-17 08:53:16');
INSERT INTO `image_resource` VALUES (227, 'upload/ed8dd20da95a4092aa71b00d548521d4.jpg', 21, 1912673217600946176, '009007', '2025-04-17 09:03:42', '2025-04-17 09:03:42');
INSERT INTO `image_resource` VALUES (228, NULL, 157, NULL, '009001', '2025-04-18 12:55:24', '2025-04-18 12:55:24');
INSERT INTO `image_resource` VALUES (229, NULL, 158, NULL, '009001', '2025-04-21 10:23:05', '2025-04-21 10:23:05');
INSERT INTO `image_resource` VALUES (230, NULL, 159, NULL, '009001', '2025-04-21 16:52:05', '2025-04-21 16:52:05');
INSERT INTO `image_resource` VALUES (231, NULL, 160, NULL, '009001', '2025-04-22 09:53:43', '2025-04-22 09:53:43');
INSERT INTO `image_resource` VALUES (232, NULL, 161, NULL, '009001', '2025-04-22 14:51:28', '2025-04-22 14:51:28');
INSERT INTO `image_resource` VALUES (233, NULL, 162, NULL, '009001', '2025-04-22 14:56:31', '2025-04-22 14:56:31');
INSERT INTO `image_resource` VALUES (234, 'upload/9256a796edc34069ba06f305b5761b0b.jpg', 164, 9001, '009001', '2025-04-30 15:41:33', '2025-04-30 15:41:34');
INSERT INTO `image_resource` VALUES (235, 'upload/3eb657aac5354ed39964258298cde460.png', 163, 9001, '009001', '2025-04-30 15:43:48', '2025-04-30 15:43:49');
INSERT INTO `image_resource` VALUES (236, 'upload/NurseQrCodeb4d3df725ea84ff8ae27d5b75569d12d.png', 163, 1917485265065213952, '009002', '2025-04-30 15:44:47', '2025-04-30 15:44:47');
INSERT INTO `image_resource` VALUES (237, 'upload/NurseQrCode959e291f67af4cb4a93636da0f0298d8.png', 164, 1917486257575952384, '009002', '2025-04-30 15:48:43', '2025-04-30 15:48:43');

-- ----------------------------
-- Table structure for medical_authorized_hospital
-- ----------------------------
DROP TABLE IF EXISTS `medical_authorized_hospital`;
CREATE TABLE `medical_authorized_hospital`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '授权医院表id',
  `parent_id` int NOT NULL DEFAULT 0 COMMENT '父医院id',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医院层级标识【001-002-...】',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '名称',
  `logo_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医院logo',
  `phone_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '联系方式',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '地址',
  `authorized` int NULL DEFAULT 0 COMMENT '权限',
  `link` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '预约链接',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '授权状态：1启用，0禁用',
  `authorized_begin_time` datetime NULL DEFAULT NULL COMMENT '授权起始日期',
  `authorized_end_time` datetime NULL DEFAULT NULL COMMENT '授权结束日期',
  `authorized_person` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授权人',
  `create_user_id` int NULL DEFAULT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `sort` int NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '授权医院' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of medical_authorized_hospital
-- ----------------------------
INSERT INTO `medical_authorized_hospital` VALUES (1, 0, '000-001', '重庆医科大学附属第一医院', 'upload/bf2f333f9cae4b989e9d55bbcf5d4a8d.png', '023-68811360', '重庆市渝中区袁家岗友谊路1号', 1, 'http://www.cq12320.cn/', 1, '2024-02-22 12:00:00', '2069-02-22 12:00:00', 'admin', 1, '2024-02-22 15:24:31', 1, '2024-07-16 12:01:00', 0, NULL, NULL, NULL, NULL, NULL, 0);
INSERT INTO `medical_authorized_hospital` VALUES (2, 0, '000-001', '重庆医科大学附属第二人民医院', 'upload/c3e0334558fb444882d05ebe4482e30a.png', '023-63693138', '重庆市渝中区临江路74号', 2, 'https://www.sahcqmu.com/', 1, '2024-07-01 12:00:00', '2024-07-31 12:00:00', 'admin', 1, '2024-07-15 14:24:09', 1, '2024-07-16 12:00:55', 0, NULL, NULL, NULL, NULL, NULL, 0);

-- ----------------------------
-- Table structure for medical_department
-- ----------------------------
DROP TABLE IF EXISTS `medical_department`;
CREATE TABLE `medical_department`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '医院科室表id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '科室名称',
  `hospital_id` int NOT NULL COMMENT '所属医院id',
  `nurse_id` int NULL DEFAULT NULL COMMENT '护士长id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医院科室表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of medical_department
-- ----------------------------
INSERT INTO `medical_department` VALUES (12, '胃肠外科', 1, NULL);
INSERT INTO `medical_department` VALUES (13, 'ewqdwd2321312', 1, NULL);

-- ----------------------------
-- Table structure for medical_information
-- ----------------------------
DROP TABLE IF EXISTS `medical_information`;
CREATE TABLE `medical_information`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '医疗信息表',
  `patient_id` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '患者id',
  `diagnostic_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '诊断类型',
  `nurse_id` int NOT NULL COMMENT '护理护士id',
  `operation_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '手术类型，1暂时性，0持久性',
  `ostomy_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '造口类型',
  `operation_time` datetime NOT NULL COMMENT '手术时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `leave_time` datetime NULL DEFAULT NULL COMMENT '出院时间',
  `into_time` datetime NULL DEFAULT NULL COMMENT '入院时间',
  `operation_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手术名称',
  `attending_doctor` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主治医生',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医疗信息表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of medical_information
-- ----------------------------
INSERT INTO `medical_information` VALUES (2, '109', '01', 106, '01', '01', '2024-07-05 00:00:00', '2024-07-16 17:01:26', '2024-07-16 17:01:26', 0, NULL, NULL, NULL, NULL, NULL, '2024-07-16 00:00:00', '2024-07-01 00:00:00', '造口术', '张医生');
INSERT INTO `medical_information` VALUES (3, '110', '01', 106, '01', '01', '2024-07-17 00:00:00', '2024-07-16 17:42:42', '2024-07-16 17:42:42', 0, NULL, NULL, NULL, NULL, NULL, '2024-07-31 00:00:00', '2024-07-17 00:00:00', '未知', '火');
INSERT INTO `medical_information` VALUES (4, '133', '03', 106, '02', '01', '2024-08-26 00:00:00', '2024-08-30 13:56:16', '2024-08-30 13:56:16', 0, NULL, NULL, NULL, NULL, NULL, '2024-08-30 00:00:00', '2024-08-22 00:00:00', '直肠根治回肠预防造口', '唐华');
INSERT INTO `medical_information` VALUES (5, '155', '03', 105, '02', '01', '2025-04-22 00:00:00', '2025-04-17 08:44:48', '2025-04-17 08:44:48', 0, NULL, NULL, NULL, NULL, NULL, '2025-04-29 00:00:00', '2025-04-14 00:00:00', '造口还纳术', '张宏宇');
INSERT INTO `medical_information` VALUES (6, '156', '04', 123, '02', '02', '2025-04-11 00:00:00', '2025-04-17 08:57:31', '2025-04-17 08:57:31', 0, NULL, NULL, NULL, NULL, NULL, '2025-04-17 00:00:00', '2025-04-06 00:00:00', '经腹会阴直肠癌根治术', '唐华、汲广岩');
INSERT INTO `medical_information` VALUES (7, '157', '04', 106, '02', '02', '2025-01-10 00:00:00', '2025-04-18 13:08:00', '2025-04-18 13:08:00', 0, NULL, NULL, NULL, NULL, NULL, '2025-04-22 00:00:00', '2025-01-07 00:00:00', 'miles', '魏正强');
INSERT INTO `medical_information` VALUES (8, '161', '04', 105, '02', '01', '2025-03-28 00:00:00', '2025-04-22 14:53:23', '2025-04-22 14:53:23', 0, NULL, NULL, NULL, NULL, NULL, '2025-04-03 00:00:00', '2025-03-26 00:00:00', '直肠癌根治术', '唐华');

-- ----------------------------
-- Table structure for mission_patient_info
-- ----------------------------
DROP TABLE IF EXISTS `mission_patient_info`;
CREATE TABLE `mission_patient_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `nurse_id` int NOT NULL COMMENT '护士id',
  `patient_id` int UNSIGNED NOT NULL COMMENT '病人id',
  `mission_id` int NOT NULL COMMENT '宣教内容id',
  `mission_title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '宣教标题',
  `status` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否完成 1:宣教内容已经阅读，0 未阅读',
  `create_user_id` int NOT NULL COMMENT '创建人id',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user_Id` int NOT NULL COMMENT '更新人id',
  `version` int NULL DEFAULT NULL COMMENT '版本号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_520_ci COMMENT = '宣教表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of mission_patient_info
-- ----------------------------

-- ----------------------------
-- Table structure for mission_template_content
-- ----------------------------
DROP TABLE IF EXISTS `mission_template_content`;
CREATE TABLE `mission_template_content`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键',
  `type` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '宣教类型，系统006001创建，护士006002创建',
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '宣教标题',
  `status` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '模板状态007001启用 007000禁用',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NOT NULL COMMENT '宣教内容',
  `create_user_id` int UNSIGNED NOT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NOT NULL COMMENT '更新人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NULL DEFAULT NULL COMMENT '版本号',
  `remark1` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  `remark2` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  `remark3` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  `remark4` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  `remark5` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_520_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_520_ci COMMENT = '宣教模板教' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of mission_template_content
-- ----------------------------

-- ----------------------------
-- Table structure for record_follow_up
-- ----------------------------
DROP TABLE IF EXISTS `record_follow_up`;
CREATE TABLE `record_follow_up`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '随访记录表',
  `nurse_id` int NOT NULL COMMENT '随访护士id',
  `patient_id` int NOT NULL COMMENT '患者id',
  `release_time` datetime NOT NULL COMMENT '问卷开始填写时间',
  `deadline` datetime NULL DEFAULT NULL COMMENT '截止时间',
  `template_id` bigint NOT NULL COMMENT '模板id',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '002001' COMMENT '随访记录状态：002001:待随访，002002:已完成，002003:失访',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '随访记录' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of record_follow_up
-- ----------------------------

-- ----------------------------
-- Table structure for record_option
-- ----------------------------
DROP TABLE IF EXISTS `record_option`;
CREATE TABLE `record_option`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '选项描述',
  `bind_problem` bigint NOT NULL COMMENT '关联问题的id',
  `score` int NULL DEFAULT NULL COMMENT '该选项分数',
  `option_order` int NOT NULL COMMENT '选项位置',
  `create_user_id` int NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 521 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '随访问题选项表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of record_option
-- ----------------------------
INSERT INTO `record_option` VALUES (8, '完全同意', 1771720827360903168, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (9, '同意', 1771720827360903168, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (10, '不确定', 1771720827360903168, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (11, '不同意', 1771720827360903168, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (12, '完全不同意', 1771720827360903168, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (13, '完全同意', 1771721256266235904, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (14, '同意', 1771721256266235904, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (15, '不确定', 1771721256266235904, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (16, '不同意', 1771721256266235904, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (17, '完全不同意', 1771721256266235904, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (18, '完全同意', 1771721582998323200, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (19, '同意', 1771721582998323200, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (20, '不确定', 1771721582998323200, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (21, '不同意', 1771721582998323200, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (22, '完全不同意', 1771721582998323200, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (23, '完全同意', 1771721738837688320, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (24, '同意', 1771721738837688320, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (25, '不确定', 1771721738837688320, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (26, '不同意', 1771721738837688320, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (27, '完全不同意', 1771721738837688320, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (28, '完全同意', 1771721920987922432, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (29, '同意', 1771721920987922432, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (30, '不确定', 1771721920987922432, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (31, '不同意', 1771721920987922432, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (32, '完全不同意', 1771721920987922432, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (33, '完全同意', 1771722108381036544, NULL, 1, 1, NULL, 1, '2024-07-16 13:18:01', 0);
INSERT INTO `record_option` VALUES (34, '同意', 1771722108381036544, NULL, 2, 1, NULL, 1, '2024-07-16 13:18:01', 0);
INSERT INTO `record_option` VALUES (35, '不确定', 1771722108381036544, NULL, 3, 1, NULL, 1, '2024-07-16 13:18:01', 0);
INSERT INTO `record_option` VALUES (36, '不同意', 1771722108381036544, NULL, 4, 1, NULL, 1, '2024-07-16 13:18:01', 0);
INSERT INTO `record_option` VALUES (37, '完全不同意', 1771722108381036544, NULL, 5, 1, NULL, 1, '2024-07-16 13:18:01', 0);
INSERT INTO `record_option` VALUES (38, '完全同意', 1771722300232695808, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (39, '同意', 1771722300232695808, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (40, '不确定', 1771722300232695808, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (41, '不同意', 1771722300232695808, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (42, '完全不同意', 1771722300232695808, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (43, '完全同意', 1771722920574451712, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (44, '同意', 1771722920574451712, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (45, '不确定', 1771722920574451712, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (46, '不同意', 1771722920574451712, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (47, '完全不同意', 1771722920574451712, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (48, '完全同意', 1771723059779207168, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (49, '同意', 1771723059779207168, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (50, '不确定', 1771723059779207168, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (51, '不同意', 1771723059779207168, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (52, '完全不同意', 1771723059779207168, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (53, '完全同意', 1771723177479766016, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (54, '同意', 1771723177479766016, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (55, '不确定', 1771723177479766016, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (56, '不同意', 1771723177479766016, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (57, '完全不同意', 1771723177479766016, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (58, '完全同意', 1771723295910133760, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (59, '同意', 1771723295910133760, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (60, '不确定', 1771723295910133760, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (61, '不同意', 1771723295910133760, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (62, '完全不同意', 1771723295910133760, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (63, '完全同意', 1771723424394248192, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (64, '同意', 1771723424394248192, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (65, '不确定', 1771723424394248192, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (66, '不同意', 1771723424394248192, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (67, '完全不同意', 1771723424394248192, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (68, '完全同意', 1771723581391241216, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (69, '同意', 1771723581391241216, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (70, '不确定', 1771723581391241216, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (71, '不同意', 1771723581391241216, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (72, '完全不同意', 1771723581391241216, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (73, '完全同意', 1771723700341702656, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (74, '同意', 1771723700341702656, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (75, '不确定', 1771723700341702656, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (76, '不同意', 1771723700341702656, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (77, '完全不同意', 1771723700341702656, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (78, '完全同意', 1771723826330206208, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (79, '同意', 1771723826330206208, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (80, '不确定', 1771723826330206208, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (81, '不同意', 1771723826330206208, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (82, '完全不同意', 1771723826330206208, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (83, '完全同意', 1771723947767889920, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (84, '同意', 1771723947767889920, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (85, '不确定', 1771723947767889920, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (86, '不同意', 1771723947767889920, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (87, '完全不同意', 1771723947767889920, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (88, '完全同意', 1771724056433917952, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (89, '同意', 1771724056433917952, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (90, '不确定', 1771724056433917952, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (91, '不同意', 1771724056433917952, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (92, '完全不同意', 1771724056433917952, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (93, '完全同意', 1771724168841265152, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (94, '同意', 1771724168841265152, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (95, '不确定', 1771724168841265152, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (96, '不同意', 1771724168841265152, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (97, '完全不同意', 1771724168841265152, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (98, '完全同意', 1771724283131854848, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (99, '同意', 1771724283131854848, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (100, '不确定', 1771724283131854848, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (101, '不同意', 1771724283131854848, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (102, '完全不同意', 1771724283131854848, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (103, '完全同意', 1771724432272916480, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (104, '同意', 1771724432272916480, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (105, '不确定', 1771724432272916480, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (106, '不同意', 1771724432272916480, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (107, '完全不同意', 1771724432272916480, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (108, '非常不符合', 1773533610666754048, NULL, 1, 1, NULL, 1, NULL, 0);
INSERT INTO `record_option` VALUES (109, '比较不符合', 1773533610666754048, NULL, 2, 1, NULL, 1, NULL, 0);
INSERT INTO `record_option` VALUES (110, '不确定', 1773533610666754048, NULL, 3, 1, NULL, 1, NULL, 0);
INSERT INTO `record_option` VALUES (111, '比较符合', 1773533610666754048, NULL, 4, 1, NULL, 1, NULL, 0);
INSERT INTO `record_option` VALUES (112, '非常符合', 1773533610666754048, NULL, 5, 1, NULL, 1, NULL, 0);
INSERT INTO `record_option` VALUES (113, '非常不符合', 1773533841982619648, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (114, '比较不符合', 1773533841982619648, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (115, '不确定', 1773533841982619648, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (116, '比较符合', 1773533841982619648, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (117, '非常符合', 1773533841982619648, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (118, '非常不符合', 1773534234590445568, NULL, 1, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (119, '比较不符合', 1773534234590445568, NULL, 2, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (120, '不确定', 1773534234590445568, NULL, 3, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (121, '比较符合', 1773534234590445568, NULL, 4, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (122, '非常符合', 1773534234590445568, NULL, 5, 1, NULL, NULL, NULL, 0);
INSERT INTO `record_option` VALUES (123, '非常不符合', 1773541668604215296, NULL, 1, 1, '2024-03-29 10:44:19', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (124, '比较不符合', 1773541668604215296, NULL, 2, 1, '2024-03-29 10:44:19', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (125, '不确定', 1773541668604215296, NULL, 3, 1, '2024-03-29 10:44:19', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (126, '比较符合', 1773541668604215296, NULL, 4, 1, '2024-03-29 10:44:19', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (127, '非常符合', 1773541668604215296, NULL, 5, 1, '2024-03-29 10:44:19', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (128, '非常不符合', 1773541823059460096, NULL, 1, 1, '2024-03-29 10:44:56', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (129, '比较不符合', 1773541823059460096, NULL, 2, 1, '2024-03-29 10:44:56', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (130, '不确定', 1773541823059460096, NULL, 3, 1, '2024-03-29 10:44:56', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (131, '比较符合', 1773541823059460096, NULL, 4, 1, '2024-03-29 10:44:56', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (132, '非常符合', 1773541823059460096, NULL, 5, 1, '2024-03-29 10:44:56', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (133, '非常不符合', 1773541948649504768, NULL, 1, 1, '2024-03-29 10:45:26', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (134, '比较不符合', 1773541948649504768, NULL, 2, 1, '2024-03-29 10:45:26', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (135, '不确定', 1773541948649504768, NULL, 3, 1, '2024-03-29 10:45:26', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (136, '比较符合', 1773541948649504768, NULL, 4, 1, '2024-03-29 10:45:26', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (137, '非常符合', 1773541948649504768, NULL, 5, 1, '2024-03-29 10:45:26', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (138, '非常不符合', 1773542071676829696, NULL, 1, 1, '2024-03-29 10:45:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (139, '比较不符合', 1773542071676829696, NULL, 2, 1, '2024-03-29 10:45:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (140, '不确定', 1773542071676829696, NULL, 3, 1, '2024-03-29 10:45:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (141, '比较符合', 1773542071676829696, NULL, 4, 1, '2024-03-29 10:45:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (142, '非常符合', 1773542071676829696, NULL, 5, 1, '2024-03-29 10:45:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (143, '非常不符合', 1773542223296724992, NULL, 1, 1, '2024-03-29 10:46:32', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (144, '比较不符合', 1773542223296724992, NULL, 2, 1, '2024-03-29 10:46:32', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (145, '不确定', 1773542223296724992, NULL, 3, 1, '2024-03-29 10:46:32', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (146, '比较符合', 1773542223296724992, NULL, 4, 1, '2024-03-29 10:46:32', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (147, '非常符合', 1773542223296724992, NULL, 5, 1, '2024-03-29 10:46:32', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (148, '非常不符合', 1773542394655014912, NULL, 1, 1, '2024-03-29 10:47:12', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (149, '比较不符合', 1773542394655014912, NULL, 2, 1, '2024-03-29 10:47:12', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (150, '不确定', 1773542394655014912, NULL, 3, 1, '2024-03-29 10:47:12', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (151, '比较符合', 1773542394655014912, NULL, 4, 1, '2024-03-29 10:47:12', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (152, '非常符合', 1773542394655014912, NULL, 5, 1, '2024-03-29 10:47:12', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (153, '非常不符合', 1773542513714528256, NULL, 1, 1, '2024-03-29 10:47:41', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (154, '比较不符合', 1773542513714528256, NULL, 2, 1, '2024-03-29 10:47:41', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (155, '不确定', 1773542513714528256, NULL, 3, 1, '2024-03-29 10:47:41', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (156, '比较符合', 1773542513714528256, NULL, 4, 1, '2024-03-29 10:47:41', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (157, '非常符合', 1773542513714528256, NULL, 5, 1, '2024-03-29 10:47:41', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (158, '非常不符合', 1773542624163135488, NULL, 1, 1, '2024-03-29 10:48:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (159, '比较不符合', 1773542624163135488, NULL, 2, 1, '2024-03-29 10:48:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (160, '不确定', 1773542624163135488, NULL, 3, 1, '2024-03-29 10:48:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (161, '比较符合', 1773542624163135488, NULL, 4, 1, '2024-03-29 10:48:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (162, '非常符合', 1773542624163135488, NULL, 5, 1, '2024-03-29 10:48:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (163, '非常不符合', 1773542749233086464, NULL, 1, 1, '2024-03-29 10:48:37', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (164, '比较不符合', 1773542749233086464, NULL, 2, 1, '2024-03-29 10:48:37', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (165, '不确定', 1773542749233086464, NULL, 3, 1, '2024-03-29 10:48:37', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (166, '比较符合', 1773542749233086464, NULL, 4, 1, '2024-03-29 10:48:37', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (167, '非常符合', 1773542749233086464, NULL, 5, 1, '2024-03-29 10:48:37', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (168, '非常不符合', 1773542877054500864, NULL, 1, 1, '2024-03-29 10:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (169, '比较不符合', 1773542877054500864, NULL, 2, 1, '2024-03-29 10:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (170, '不确定', 1773542877054500864, NULL, 3, 1, '2024-03-29 10:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (171, '比较符合', 1773542877054500864, NULL, 4, 1, '2024-03-29 10:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (172, '非常符合', 1773542877054500864, NULL, 5, 1, '2024-03-29 10:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (173, '非常不符合', 1773542993811341312, NULL, 1, 1, '2024-03-29 10:49:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (174, '比较不符合', 1773542993811341312, NULL, 2, 1, '2024-03-29 10:49:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (175, '不确定', 1773542993811341312, NULL, 3, 1, '2024-03-29 10:49:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (176, '比较符合', 1773542993811341312, NULL, 4, 1, '2024-03-29 10:49:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (177, '非常符合', 1773542993811341312, NULL, 5, 1, '2024-03-29 10:49:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (178, '非常不符合', 1773543128972787712, NULL, 1, 1, '2024-03-29 10:50:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (179, '比较不符合', 1773543128972787712, NULL, 2, 1, '2024-03-29 10:50:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (180, '不确定', 1773543128972787712, NULL, 3, 1, '2024-03-29 10:50:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (181, '比较符合', 1773543128972787712, NULL, 4, 1, '2024-03-29 10:50:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (182, '非常符合', 1773543128972787712, NULL, 5, 1, '2024-03-29 10:50:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (183, '非常不符合', 1773543256278302720, NULL, 1, 1, '2024-03-29 10:50:38', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (184, '比较不符合', 1773543256278302720, NULL, 2, 1, '2024-03-29 10:50:38', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (185, '不确定', 1773543256278302720, NULL, 3, 1, '2024-03-29 10:50:38', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (186, '比较符合', 1773543256278302720, NULL, 4, 1, '2024-03-29 10:50:38', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (187, '非常符合', 1773543256278302720, NULL, 5, 1, '2024-03-29 10:50:38', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (188, '非常不同意', 1773560535414079488, NULL, 1, 1, '2024-03-29 11:59:17', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (189, '不同意', 1773560535414079488, NULL, 2, 1, '2024-03-29 11:59:17', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (190, '同意', 1773560535414079488, NULL, 3, 1, '2024-03-29 11:59:17', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (191, '非常同意', 1773560535414079488, NULL, 4, 1, '2024-03-29 11:59:17', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (192, '不适用', 1773560535414079488, NULL, 5, 1, '2024-03-29 11:59:17', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (193, '非常不同意', 1773560670873321472, NULL, 1, 1, '2024-03-29 11:59:50', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (194, '不同意', 1773560670873321472, NULL, 2, 1, '2024-03-29 11:59:50', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (195, '同意', 1773560670873321472, NULL, 3, 1, '2024-03-29 11:59:50', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (196, '非常同意', 1773560670873321472, NULL, 4, 1, '2024-03-29 11:59:50', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (197, '不适用', 1773560670873321472, NULL, 5, 1, '2024-03-29 11:59:50', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (198, '非常不同意', 1773560810870800384, NULL, 1, 1, '2024-03-29 12:00:23', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (199, '不同意', 1773560810870800384, NULL, 2, 1, '2024-03-29 12:00:23', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (200, '同意', 1773560810870800384, NULL, 3, 1, '2024-03-29 12:00:23', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (201, '非常同意', 1773560810870800384, NULL, 4, 1, '2024-03-29 12:00:23', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (202, '不适用', 1773560810870800384, NULL, 5, 1, '2024-03-29 12:00:23', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (203, '非常不同意', 1773560943213674496, NULL, 1, 1, '2024-03-29 12:00:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (204, '不同意', 1773560943213674496, NULL, 2, 1, '2024-03-29 12:00:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (205, '同意', 1773560943213674496, NULL, 3, 1, '2024-03-29 12:00:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (206, '非常同意', 1773560943213674496, NULL, 4, 1, '2024-03-29 12:00:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (207, '不适用', 1773560943213674496, NULL, 5, 1, '2024-03-29 12:00:55', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (208, '非常不同意', 1773561069684523008, NULL, 1, 1, '2024-03-29 12:01:25', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (209, '不同意', 1773561069684523008, NULL, 2, 1, '2024-03-29 12:01:25', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (210, '同意', 1773561069684523008, NULL, 3, 1, '2024-03-29 12:01:25', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (211, '非常同意', 1773561069684523008, NULL, 4, 1, '2024-03-29 12:01:25', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (212, '不适用', 1773561069684523008, NULL, 5, 1, '2024-03-29 12:01:25', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (213, '非常不同意', 1773561180674195456, NULL, 1, 1, '2024-03-29 12:01:51', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (214, '不同意', 1773561180674195456, NULL, 2, 1, '2024-03-29 12:01:51', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (215, '同意', 1773561180674195456, NULL, 3, 1, '2024-03-29 12:01:51', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (216, '非常同意', 1773561180674195456, NULL, 4, 1, '2024-03-29 12:01:51', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (217, '不适用', 1773561180674195456, NULL, 5, 1, '2024-03-29 12:01:51', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (218, '非常不同意', 1773561306872414208, NULL, 1, 1, '2024-03-29 12:02:21', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (219, '不同意', 1773561306872414208, NULL, 2, 1, '2024-03-29 12:02:21', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (220, '同意', 1773561306872414208, NULL, 3, 1, '2024-03-29 12:02:21', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (221, '非常同意', 1773561306872414208, NULL, 4, 1, '2024-03-29 12:02:21', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (222, '不适用', 1773561306872414208, NULL, 5, 1, '2024-03-29 12:02:21', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (223, '非常不同意', 1773561418088579072, NULL, 1, 1, '2024-03-29 12:02:48', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (224, '不同意', 1773561418088579072, NULL, 2, 1, '2024-03-29 12:02:48', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (225, '同意', 1773561418088579072, NULL, 3, 1, '2024-03-29 12:02:48', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (226, '非常同意', 1773561418088579072, NULL, 4, 1, '2024-03-29 12:02:48', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (227, '不适用', 1773561418088579072, NULL, 5, 1, '2024-03-29 12:02:48', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (228, '非常不同意', 1773561525412429824, NULL, 1, 1, '2024-03-29 12:03:13', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (229, '不同意', 1773561525412429824, NULL, 2, 1, '2024-03-29 12:03:13', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (230, '同意', 1773561525412429824, NULL, 3, 1, '2024-03-29 12:03:13', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (231, '非常同意', 1773561525412429824, NULL, 4, 1, '2024-03-29 12:03:13', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (232, '不适用', 1773561525412429824, NULL, 5, 1, '2024-03-29 12:03:13', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (233, '非常不同意', 1773561645868646400, NULL, 1, 1, '2024-03-29 12:03:42', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (234, '不同意', 1773561645868646400, NULL, 2, 1, '2024-03-29 12:03:42', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (235, '同意', 1773561645868646400, NULL, 3, 1, '2024-03-29 12:03:42', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (236, '非常同意', 1773561645868646400, NULL, 4, 1, '2024-03-29 12:03:42', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (237, '不适用', 1773561645868646400, NULL, 5, 1, '2024-03-29 12:03:42', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (238, '非常不同意', 1773561752806621184, NULL, 1, 1, '2024-03-29 12:04:08', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (239, '不同意', 1773561752806621184, NULL, 2, 1, '2024-03-29 12:04:08', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (240, '同意', 1773561752806621184, NULL, 3, 1, '2024-03-29 12:04:08', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (241, '非常同意', 1773561752806621184, NULL, 4, 1, '2024-03-29 12:04:08', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (242, '不适用', 1773561752806621184, NULL, 5, 1, '2024-03-29 12:04:08', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (243, '非常不同意', 1773561869097893888, NULL, 1, 1, '2024-03-29 12:04:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (244, '不同意', 1773561869097893888, NULL, 2, 1, '2024-03-29 12:04:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (245, '同意', 1773561869097893888, NULL, 3, 1, '2024-03-29 12:04:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (246, '非常同意', 1773561869097893888, NULL, 4, 1, '2024-03-29 12:04:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (247, '不适用', 1773561869097893888, NULL, 5, 1, '2024-03-29 12:04:35', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (248, '非常不同意', 1773561992116830208, NULL, 1, 1, '2024-03-29 12:05:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (249, '不同意', 1773561992116830208, NULL, 2, 1, '2024-03-29 12:05:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (250, '同意', 1773561992116830208, NULL, 3, 1, '2024-03-29 12:05:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (251, '非常同意', 1773561992116830208, NULL, 4, 1, '2024-03-29 12:05:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (252, '不适用', 1773561992116830208, NULL, 5, 1, '2024-03-29 12:05:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (257, '完全不会', 1810249378561130496, NULL, 1, 18, '2024-07-08 17:47:39', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (258, '好几天', 1810249378561130496, NULL, 2, 18, '2024-07-08 17:47:39', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (259, '超过一周', 1810249378561130496, NULL, 3, 18, '2024-07-08 17:47:39', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (260, '几乎每天', 1810249378561130496, NULL, 4, 18, '2024-07-08 17:47:39', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (261, '完全不会', 1810249467618787328, NULL, 1, 1, '2024-07-08 17:48:01', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (262, '好几天', 1810249467618787328, NULL, 2, 1, '2024-07-08 17:48:01', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (263, '超过一周', 1810249467618787328, NULL, 3, 1, '2024-07-08 17:48:01', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (264, '几乎每天', 1810249467618787328, NULL, 4, 1, '2024-07-08 17:48:01', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (265, '完全不会', 1810249736582725632, NULL, 1, 1, '2024-07-08 17:49:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (266, '好几天', 1810249736582725632, NULL, 2, 1, '2024-07-08 17:49:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (267, '超过一周', 1810249736582725632, NULL, 3, 1, '2024-07-08 17:49:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (268, '几乎每天', 1810249736582725632, NULL, 4, 1, '2024-07-08 17:49:05', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (269, '完全不会', 1810249744866476032, NULL, 1, 18, '2024-07-08 17:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (270, '好几天', 1810249744866476032, NULL, 2, 18, '2024-07-08 17:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (271, '超过一周', 1810249744866476032, NULL, 3, 18, '2024-07-08 17:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (272, '几乎每天', 1810249744866476032, NULL, 4, 18, '2024-07-08 17:49:07', NULL, NULL, 0);
INSERT INTO `record_option` VALUES (273, '病人对造口无兴趣／很难接受造口的存在', 1905082570295607296, NULL, 1, 1, '2025-03-27 10:20:54', NULL, '2025-03-27 10:20:54', 0);
INSERT INTO `record_option` VALUES (274, '病人在护士的提议下观察并触摸造口', 1905082570295607296, NULL, 2, 1, '2025-03-27 10:20:54', NULL, '2025-03-27 10:20:54', 0);
INSERT INTO `record_option` VALUES (275, '病人主动观察并触摸造口', 1905082570295607296, NULL, 3, 1, '2025-03-27 10:20:54', NULL, '2025-03-27 10:20:54', 0);
INSERT INTO `record_option` VALUES (276, '病人接受造口的长期存在并为未来做好准备', 1905082570295607296, NULL, 4, 1, '2025-03-27 10:20:54', NULL, '2025-03-27 10:20:54', 0);
INSERT INTO `record_option` VALUES (277, '护士移除造口装置', 1905083040674217984, NULL, 1, 1, '2025-03-27 10:22:46', NULL, '2025-03-27 10:22:46', 0);
INSERT INTO `record_option` VALUES (278, '病人在他人的协助下移除造口装置', 1905083040674217984, NULL, 2, 1, '2025-03-27 10:22:46', NULL, '2025-03-27 10:22:46', 0);
INSERT INTO `record_option` VALUES (279, '病人在他人的语言指导下移除造口装置', 1905083040674217984, NULL, 3, 1, '2025-03-27 10:22:46', NULL, '2025-03-27 10:22:46', 0);
INSERT INTO `record_option` VALUES (280, '病人能独立移除造口装置', 1905083040674217984, NULL, 4, 1, '2025-03-27 10:22:46', NULL, '2025-03-27 10:22:46', 0);
INSERT INTO `record_option` VALUES (281, '护士测量造口径口', 1905083326075633664, NULL, 1, 1, '2025-03-27 10:23:54', NULL, '2025-03-27 10:23:54', 0);
INSERT INTO `record_option` VALUES (282, '病人在他人协助下才能准确测量造口径口', 1905083326075633664, NULL, 2, 1, '2025-03-27 10:23:54', NULL, '2025-03-27 10:23:54', 0);
INSERT INTO `record_option` VALUES (283, '病人在他人的语言指导下才能准确测量造口径口', 1905083326075633664, NULL, 3, 1, '2025-03-27 10:23:54', NULL, '2025-03-27 10:23:54', 0);
INSERT INTO `record_option` VALUES (284, '病人可以独立准确地测量造口径口', 1905083326075633664, NULL, 4, 1, '2025-03-27 10:23:54', NULL, '2025-03-27 10:23:54', 0);
INSERT INTO `record_option` VALUES (285, '护士裁剪造口径口的大小', 1905083606984949760, NULL, 1, 1, '2025-03-27 10:25:01', NULL, '2025-03-27 10:25:01', 0);
INSERT INTO `record_option` VALUES (286, '病人在他人协助下裁剪造口径口的大小', 1905083606984949760, NULL, 2, 1, '2025-03-27 10:25:01', NULL, '2025-03-27 10:25:01', 0);
INSERT INTO `record_option` VALUES (287, '病人在他人的语言指导下裁剪造口径口的大小', 1905083606984949760, NULL, 3, 1, '2025-03-27 10:25:01', NULL, '2025-03-27 10:25:01', 0);
INSERT INTO `record_option` VALUES (288, '病人可以独立裁剪造口径口的大小', 1905083606984949760, NULL, 4, 1, '2025-03-27 10:25:01', NULL, '2025-03-27 10:25:01', 0);
INSERT INTO `record_option` VALUES (289, '护士清洁并擦干造口处皮肤', 1905083799281205248, NULL, 1, 1, '2025-03-27 10:25:47', NULL, '2025-03-27 10:25:47', 0);
INSERT INTO `record_option` VALUES (290, '病人在他人协助下清洁并擦干造口处皮肤', 1905083799281205248, NULL, 2, 1, '2025-03-27 10:25:47', NULL, '2025-03-27 10:25:47', 0);
INSERT INTO `record_option` VALUES (291, '病人在他人的语言指导下清洁并擦干造口处皮肤', 1905083799281205248, NULL, 3, 1, '2025-03-27 10:25:47', NULL, '2025-03-27 10:25:47', 0);
INSERT INTO `record_option` VALUES (292, '病人能独立清洁并擦干造口处皮肤', 1905083799281205248, NULL, 4, 1, '2025-03-27 10:25:47', NULL, '2025-03-27 10:25:47', 0);
INSERT INTO `record_option` VALUES (293, '护士安装新的造口装置', 1905084005783568384, NULL, 1, 1, '2025-03-27 10:26:36', NULL, '2025-03-27 10:26:36', 0);
INSERT INTO `record_option` VALUES (294, '病人在他人协助下安装新的造口装置', 1905084005783568384, NULL, 2, 1, '2025-03-27 10:26:36', NULL, '2025-03-27 10:26:36', 0);
INSERT INTO `record_option` VALUES (295, '病人在他人的语言指导下安装新的造口装置', 1905084005783568384, NULL, 3, 1, '2025-03-27 10:26:36', NULL, '2025-03-27 10:26:36', 0);
INSERT INTO `record_option` VALUES (296, '病人能独立安装新的造口装置', 1905084005783568384, NULL, 4, 1, '2025-03-27 10:26:36', NULL, '2025-03-27 10:26:36', 0);
INSERT INTO `record_option` VALUES (297, '护士排空并更换造口袋', 1905084156883369984, NULL, 1, 1, '2025-03-27 10:27:12', NULL, '2025-03-27 10:27:12', 0);
INSERT INTO `record_option` VALUES (298, '病人在他人协助下排空并更换造口袋', 1905084156883369984, NULL, 2, 1, '2025-03-27 10:27:12', NULL, '2025-03-27 10:27:12', 0);
INSERT INTO `record_option` VALUES (299, '病人在他人的语言指导下排空并更换造口袋', 1905084156883369984, NULL, 3, 1, '2025-03-27 10:27:12', NULL, '2025-03-27 10:27:12', 0);
INSERT INTO `record_option` VALUES (300, '病人能独立排空并更换造口袋', 1905084156883369984, NULL, 4, 1, '2025-03-27 10:27:12', NULL, '2025-03-27 10:27:12', 0);
INSERT INTO `record_option` VALUES (301, '总是', 1905093273295388672, NULL, 1, 1, '2025-03-27 11:03:26', NULL, '2025-03-27 11:03:25', 0);
INSERT INTO `record_option` VALUES (302, '经常', 1905093273295388672, NULL, 2, 1, '2025-03-27 11:03:26', NULL, '2025-03-27 11:03:25', 0);
INSERT INTO `record_option` VALUES (303, '有时', 1905093273295388672, NULL, 3, 1, '2025-03-27 11:03:26', NULL, '2025-03-27 11:03:25', 0);
INSERT INTO `record_option` VALUES (304, '很少/从未', 1905093273295388672, NULL, 4, 1, '2025-03-27 11:03:26', NULL, '2025-03-27 11:03:25', 0);
INSERT INTO `record_option` VALUES (305, '总是', 1905093503369740288, NULL, 1, 1, '2025-03-27 11:04:21', NULL, '2025-03-27 11:04:20', 0);
INSERT INTO `record_option` VALUES (306, '经常', 1905093503369740288, NULL, 2, 1, '2025-03-27 11:04:21', NULL, '2025-03-27 11:04:20', 0);
INSERT INTO `record_option` VALUES (307, '有时', 1905093503369740288, NULL, 3, 1, '2025-03-27 11:04:21', NULL, '2025-03-27 11:04:20', 0);
INSERT INTO `record_option` VALUES (308, '很少/从未', 1905093503369740288, NULL, 4, 1, '2025-03-27 11:04:21', NULL, '2025-03-27 11:04:20', 0);
INSERT INTO `record_option` VALUES (309, '总是', 1905093660853272576, NULL, 1, 1, '2025-03-27 11:04:58', NULL, '2025-03-27 11:04:58', 0);
INSERT INTO `record_option` VALUES (310, '经常', 1905093660853272576, NULL, 2, 1, '2025-03-27 11:04:58', NULL, '2025-03-27 11:04:58', 0);
INSERT INTO `record_option` VALUES (311, '有时', 1905093660853272576, NULL, 3, 1, '2025-03-27 11:04:58', NULL, '2025-03-27 11:04:58', 0);
INSERT INTO `record_option` VALUES (312, '很少/从未', 1905093660853272576, NULL, 4, 1, '2025-03-27 11:04:58', NULL, '2025-03-27 11:04:58', 0);
INSERT INTO `record_option` VALUES (313, '总是', 1905093802163568640, NULL, 1, 1, '2025-03-27 11:05:32', NULL, '2025-03-27 11:05:32', 0);
INSERT INTO `record_option` VALUES (314, '经常', 1905093802163568640, NULL, 2, 1, '2025-03-27 11:05:32', NULL, '2025-03-27 11:05:32', 0);
INSERT INTO `record_option` VALUES (315, '有时', 1905093802163568640, NULL, 3, 1, '2025-03-27 11:05:32', NULL, '2025-03-27 11:05:32', 0);
INSERT INTO `record_option` VALUES (316, '很少/从未', 1905093802163568640, NULL, 4, 1, '2025-03-27 11:05:32', NULL, '2025-03-27 11:05:32', 0);
INSERT INTO `record_option` VALUES (317, '总是', 1905093927279656960, NULL, 1, 1, '2025-03-27 11:06:02', NULL, '2025-03-27 11:06:01', 0);
INSERT INTO `record_option` VALUES (318, '经常', 1905093927279656960, NULL, 2, 1, '2025-03-27 11:06:02', NULL, '2025-03-27 11:06:01', 0);
INSERT INTO `record_option` VALUES (319, '有时', 1905093927279656960, NULL, 3, 1, '2025-03-27 11:06:02', NULL, '2025-03-27 11:06:01', 0);
INSERT INTO `record_option` VALUES (320, '很少/从未', 1905093927279656960, NULL, 4, 1, '2025-03-27 11:06:02', NULL, '2025-03-27 11:06:01', 0);
INSERT INTO `record_option` VALUES (321, '总是', 1905094054174130176, NULL, 1, 1, '2025-03-27 11:06:32', NULL, '2025-03-27 11:06:32', 0);
INSERT INTO `record_option` VALUES (322, '经常', 1905094054174130176, NULL, 2, 1, '2025-03-27 11:06:32', NULL, '2025-03-27 11:06:32', 0);
INSERT INTO `record_option` VALUES (323, '有时', 1905094054174130176, NULL, 3, 1, '2025-03-27 11:06:32', NULL, '2025-03-27 11:06:32', 0);
INSERT INTO `record_option` VALUES (324, '很少/从未', 1905094054174130176, NULL, 4, 1, '2025-03-27 11:06:32', NULL, '2025-03-27 11:06:32', 0);
INSERT INTO `record_option` VALUES (325, '总是', 1905094198542073856, NULL, 1, 1, '2025-03-27 11:07:07', NULL, '2025-03-27 11:07:06', 0);
INSERT INTO `record_option` VALUES (326, '经常', 1905094198542073856, NULL, 2, 1, '2025-03-27 11:07:07', NULL, '2025-03-27 11:07:06', 0);
INSERT INTO `record_option` VALUES (327, '有时', 1905094198542073856, NULL, 3, 1, '2025-03-27 11:07:07', NULL, '2025-03-27 11:07:06', 0);
INSERT INTO `record_option` VALUES (328, '很少/从未', 1905094198542073856, NULL, 4, 1, '2025-03-27 11:07:07', NULL, '2025-03-27 11:07:06', 0);
INSERT INTO `record_option` VALUES (329, '总是', 1905094351348957184, NULL, 1, 1, '2025-03-27 11:07:43', NULL, '2025-03-27 11:07:42', 0);
INSERT INTO `record_option` VALUES (330, '经常', 1905094351348957184, NULL, 2, 1, '2025-03-27 11:07:43', NULL, '2025-03-27 11:07:42', 0);
INSERT INTO `record_option` VALUES (331, '有时', 1905094351348957184, NULL, 3, 1, '2025-03-27 11:07:43', NULL, '2025-03-27 11:07:42', 0);
INSERT INTO `record_option` VALUES (332, '很少/从未', 1905094351348957184, NULL, 4, 1, '2025-03-27 11:07:43', NULL, '2025-03-27 11:07:42', 0);
INSERT INTO `record_option` VALUES (333, '总是', 1905094572690767872, NULL, 1, 1, '2025-03-27 11:08:36', NULL, '2025-03-27 11:08:35', 0);
INSERT INTO `record_option` VALUES (334, '经常', 1905094572690767872, NULL, 2, 1, '2025-03-27 11:08:36', NULL, '2025-03-27 11:08:35', 0);
INSERT INTO `record_option` VALUES (335, '有时', 1905094572690767872, NULL, 3, 1, '2025-03-27 11:08:36', NULL, '2025-03-27 11:08:35', 0);
INSERT INTO `record_option` VALUES (336, '很少/从未', 1905094572690767872, NULL, 4, 1, '2025-03-27 11:08:36', NULL, '2025-03-27 11:08:35', 0);
INSERT INTO `record_option` VALUES (337, '总是', 1905094696380792832, NULL, 1, 1, '2025-03-27 11:09:05', NULL, '2025-03-27 11:09:05', 0);
INSERT INTO `record_option` VALUES (338, '经常', 1905094696380792832, NULL, 2, 1, '2025-03-27 11:09:05', NULL, '2025-03-27 11:09:05', 0);
INSERT INTO `record_option` VALUES (339, '有时', 1905094696380792832, NULL, 3, 1, '2025-03-27 11:09:05', NULL, '2025-03-27 11:09:05', 0);
INSERT INTO `record_option` VALUES (340, '很少/从未', 1905094696380792832, NULL, 4, 1, '2025-03-27 11:09:05', NULL, '2025-03-27 11:09:05', 0);
INSERT INTO `record_option` VALUES (341, '总是', 1905094915130523648, NULL, 1, 1, '2025-03-27 11:09:57', NULL, '2025-03-27 11:09:57', 0);
INSERT INTO `record_option` VALUES (342, '经常 ', 1905094915130523648, NULL, 2, 1, '2025-03-27 11:09:57', NULL, '2025-03-27 11:09:57', 0);
INSERT INTO `record_option` VALUES (343, '有时', 1905094915130523648, NULL, 3, 1, '2025-03-27 11:09:57', NULL, '2025-03-27 11:09:57', 0);
INSERT INTO `record_option` VALUES (344, '很少/从未', 1905094915130523648, NULL, 4, 1, '2025-03-27 11:09:57', NULL, '2025-03-27 11:09:57', 0);
INSERT INTO `record_option` VALUES (345, '无影响', 1905094915130523648, NULL, 5, 1, '2025-03-27 11:09:57', NULL, '2025-03-27 11:09:57', 0);
INSERT INTO `record_option` VALUES (346, '总是', 1905095064565186560, NULL, 1, 1, '2025-03-27 11:10:33', NULL, '2025-03-27 11:10:33', 0);
INSERT INTO `record_option` VALUES (347, '经常', 1905095064565186560, NULL, 2, 1, '2025-03-27 11:10:33', NULL, '2025-03-27 11:10:33', 0);
INSERT INTO `record_option` VALUES (348, '有时', 1905095064565186560, NULL, 3, 1, '2025-03-27 11:10:33', NULL, '2025-03-27 11:10:33', 0);
INSERT INTO `record_option` VALUES (349, '很少/从未', 1905095064565186560, NULL, 4, 1, '2025-03-27 11:10:33', NULL, '2025-03-27 11:10:33', 0);
INSERT INTO `record_option` VALUES (350, '无影响', 1905095064565186560, NULL, 5, 1, '2025-03-27 11:10:33', NULL, '2025-03-27 11:10:33', 0);
INSERT INTO `record_option` VALUES (351, '总是', 1905095218361925632, NULL, 1, 1, '2025-03-27 11:11:10', NULL, '2025-03-27 11:11:09', 0);
INSERT INTO `record_option` VALUES (352, '经常', 1905095218361925632, NULL, 2, 1, '2025-03-27 11:11:10', NULL, '2025-03-27 11:11:09', 0);
INSERT INTO `record_option` VALUES (353, '有时', 1905095218361925632, NULL, 3, 1, '2025-03-27 11:11:10', NULL, '2025-03-27 11:11:09', 0);
INSERT INTO `record_option` VALUES (354, '很少/从未', 1905095218361925632, NULL, 4, 1, '2025-03-27 11:11:10', NULL, '2025-03-27 11:11:09', 0);
INSERT INTO `record_option` VALUES (355, '无影响', 1905095218361925632, NULL, 5, 1, '2025-03-27 11:11:10', NULL, '2025-03-27 11:11:09', 0);
INSERT INTO `record_option` VALUES (356, '总是', 1905095369415589888, NULL, 1, 1, '2025-03-27 11:11:46', NULL, '2025-03-27 11:11:45', 0);
INSERT INTO `record_option` VALUES (357, '经常', 1905095369415589888, NULL, 2, 1, '2025-03-27 11:11:46', NULL, '2025-03-27 11:11:45', 0);
INSERT INTO `record_option` VALUES (358, '有时', 1905095369415589888, NULL, 3, 1, '2025-03-27 11:11:46', NULL, '2025-03-27 11:11:45', 0);
INSERT INTO `record_option` VALUES (359, '很少/从未', 1905095369415589888, NULL, 4, 1, '2025-03-27 11:11:46', NULL, '2025-03-27 11:11:45', 0);
INSERT INTO `record_option` VALUES (360, '无影响', 1905095369415589888, NULL, 5, 1, '2025-03-27 11:11:46', NULL, '2025-03-27 11:11:45', 0);
INSERT INTO `record_option` VALUES (361, '总是', 1905095512034508800, NULL, 1, 1, '2025-03-27 11:12:20', NULL, '2025-03-27 11:12:19', 0);
INSERT INTO `record_option` VALUES (362, '经常', 1905095512034508800, NULL, 2, 1, '2025-03-27 11:12:20', NULL, '2025-03-27 11:12:19', 0);
INSERT INTO `record_option` VALUES (363, '有时', 1905095512034508800, NULL, 3, 1, '2025-03-27 11:12:20', NULL, '2025-03-27 11:12:19', 0);
INSERT INTO `record_option` VALUES (364, '很少/从未', 1905095512034508800, NULL, 4, 1, '2025-03-27 11:12:20', NULL, '2025-03-27 11:12:19', 0);
INSERT INTO `record_option` VALUES (365, '无影响', 1905095512034508800, NULL, 5, 1, '2025-03-27 11:12:20', NULL, '2025-03-27 11:12:19', 0);
INSERT INTO `record_option` VALUES (366, '总是', 1905095658906451968, NULL, 1, 1, '2025-03-27 11:12:55', NULL, '2025-03-27 11:12:54', 0);
INSERT INTO `record_option` VALUES (367, '经常', 1905095658906451968, NULL, 2, 1, '2025-03-27 11:12:55', NULL, '2025-03-27 11:12:54', 0);
INSERT INTO `record_option` VALUES (368, '有时', 1905095658906451968, NULL, 3, 1, '2025-03-27 11:12:55', NULL, '2025-03-27 11:12:54', 0);
INSERT INTO `record_option` VALUES (369, '很少/从未', 1905095658906451968, NULL, 4, 1, '2025-03-27 11:12:55', NULL, '2025-03-27 11:12:54', 0);
INSERT INTO `record_option` VALUES (370, '无影响', 1905095658906451968, NULL, 5, 1, '2025-03-27 11:12:55', NULL, '2025-03-27 11:12:54', 0);
INSERT INTO `record_option` VALUES (371, '总是', 1905095820609454080, NULL, 1, 1, '2025-03-27 11:13:33', NULL, '2025-03-27 11:13:33', 0);
INSERT INTO `record_option` VALUES (372, '经常', 1905095820609454080, NULL, 2, 1, '2025-03-27 11:13:33', NULL, '2025-03-27 11:13:33', 0);
INSERT INTO `record_option` VALUES (373, '有时', 1905095820609454080, NULL, 3, 1, '2025-03-27 11:13:33', NULL, '2025-03-27 11:13:33', 0);
INSERT INTO `record_option` VALUES (374, '很少/从未', 1905095820609454080, NULL, 4, 1, '2025-03-27 11:13:33', NULL, '2025-03-27 11:13:33', 0);
INSERT INTO `record_option` VALUES (375, '无影响', 1905095820609454080, NULL, 5, 1, '2025-03-27 11:13:33', NULL, '2025-03-27 11:13:33', 0);
INSERT INTO `record_option` VALUES (376, '总是', 1905095958140682240, NULL, 1, 1, '2025-03-27 11:14:06', NULL, '2025-03-27 11:14:06', 0);
INSERT INTO `record_option` VALUES (377, '经常', 1905095958140682240, NULL, 2, 1, '2025-03-27 11:14:06', NULL, '2025-03-27 11:14:06', 0);
INSERT INTO `record_option` VALUES (378, '有时', 1905095958140682240, NULL, 3, 1, '2025-03-27 11:14:06', NULL, '2025-03-27 11:14:06', 0);
INSERT INTO `record_option` VALUES (379, '很少/从未', 1905095958140682240, NULL, 4, 1, '2025-03-27 11:14:06', NULL, '2025-03-27 11:14:06', 0);
INSERT INTO `record_option` VALUES (380, '无影响', 1905095958140682240, NULL, 5, 1, '2025-03-27 11:14:06', NULL, '2025-03-27 11:14:06', 0);
INSERT INTO `record_option` VALUES (381, '总是', 1905096126667816960, NULL, 1, 1, '2025-03-27 11:14:46', NULL, '2025-03-27 11:14:46', 0);
INSERT INTO `record_option` VALUES (382, '经常', 1905096126667816960, NULL, 2, 1, '2025-03-27 11:14:46', NULL, '2025-03-27 11:14:46', 0);
INSERT INTO `record_option` VALUES (383, '有时', 1905096126667816960, NULL, 3, 1, '2025-03-27 11:14:46', NULL, '2025-03-27 11:14:46', 0);
INSERT INTO `record_option` VALUES (384, '很少/从未', 1905096126667816960, NULL, 4, 1, '2025-03-27 11:14:46', NULL, '2025-03-27 11:14:46', 0);
INSERT INTO `record_option` VALUES (385, '总是', 1905096257517518848, NULL, 1, 1, '2025-03-27 11:15:17', NULL, '2025-03-27 11:15:17', 0);
INSERT INTO `record_option` VALUES (386, '经常', 1905096257517518848, NULL, 2, 1, '2025-03-27 11:15:17', NULL, '2025-03-27 11:15:17', 0);
INSERT INTO `record_option` VALUES (387, '有时', 1905096257517518848, NULL, 3, 1, '2025-03-27 11:15:17', NULL, '2025-03-27 11:15:17', 0);
INSERT INTO `record_option` VALUES (388, '很少/从未', 1905096257517518848, NULL, 4, 1, '2025-03-27 11:15:17', NULL, '2025-03-27 11:15:17', 0);
INSERT INTO `record_option` VALUES (389, '总是', 1905096364740706304, NULL, 1, 1, '2025-03-27 11:15:43', NULL, '2025-03-27 11:15:42', 0);
INSERT INTO `record_option` VALUES (390, '经常', 1905096364740706304, NULL, 2, 1, '2025-03-27 11:15:43', NULL, '2025-03-27 11:15:42', 0);
INSERT INTO `record_option` VALUES (391, '有时', 1905096364740706304, NULL, 3, 1, '2025-03-27 11:15:43', NULL, '2025-03-27 11:15:42', 0);
INSERT INTO `record_option` VALUES (392, '很少/从未', 1905096364740706304, NULL, 4, 1, '2025-03-27 11:15:43', NULL, '2025-03-27 11:15:42', 0);
INSERT INTO `record_option` VALUES (393, '总是', 1905096489005350912, NULL, 1, 1, '2025-03-27 11:16:13', NULL, '2025-03-27 11:16:12', 0);
INSERT INTO `record_option` VALUES (394, '经常', 1905096489005350912, NULL, 2, 1, '2025-03-27 11:16:13', NULL, '2025-03-27 11:16:12', 0);
INSERT INTO `record_option` VALUES (395, '有时', 1905096489005350912, NULL, 3, 1, '2025-03-27 11:16:13', NULL, '2025-03-27 11:16:12', 0);
INSERT INTO `record_option` VALUES (396, '很少/从未', 1905096489005350912, NULL, 4, 1, '2025-03-27 11:16:13', NULL, '2025-03-27 11:16:12', 0);
INSERT INTO `record_option` VALUES (457, '男', 1916060807515471872, NULL, 1, 106, '2025-04-26 17:24:30', NULL, '2025-04-26 17:24:29', 0);
INSERT INTO `record_option` VALUES (458, '女', 1916060807515471872, NULL, 2, 106, '2025-04-26 17:24:30', NULL, '2025-04-26 17:24:29', 0);
INSERT INTO `record_option` VALUES (493, '是', 1916065031083130880, NULL, 1, 106, '2025-04-26 17:41:17', NULL, '2025-04-26 17:41:16', 0);
INSERT INTO `record_option` VALUES (494, '否', 1916065031083130880, NULL, 2, 106, '2025-04-26 17:41:17', NULL, '2025-04-26 17:41:16', 0);
INSERT INTO `record_option` VALUES (510, '是', 1916066522678296576, NULL, 1, 106, '2025-04-26 17:47:12', NULL, '2025-04-26 17:47:12', 0);
INSERT INTO `record_option` VALUES (511, '否', 1916066522678296576, NULL, 2, 106, '2025-04-26 17:47:12', NULL, '2025-04-26 17:47:12', 0);
INSERT INTO `record_option` VALUES (519, '病人对造口无兴趣／很难接受造口的存在', 1916698540353126400, NULL, 1, 1, '2025-04-28 11:38:37', NULL, '2025-04-28 11:38:37', 0);
INSERT INTO `record_option` VALUES (520, '病人在护士的提议下观察并触摸造口', 1916698540353126400, NULL, 2, 1, '2025-04-28 11:38:37', NULL, '2025-04-28 11:38:37', 0);

-- ----------------------------
-- Table structure for record_problem
-- ----------------------------
DROP TABLE IF EXISTS `record_problem`;
CREATE TABLE `record_problem`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '问题描述',
  `question_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '问题类型，选择题008001，简答题008002，多选题008003',
  `create_user_id` int NULL DEFAULT NULL COMMENT '创建者【护士id】',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1917864583406682113 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '随访问卷问题表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of record_problem
-- ----------------------------
INSERT INTO `record_problem` VALUES (1771720827360903168, '我不愿意看到或碰到我的造口', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771721256266235904, '即使有造口，我也感到生活有意义', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771721582998323200, '我和以前一样，享受我的饮食', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771721738837688320, '造口限制我洗澡', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771721920987922432, '我睡的很好，不担心我的造口', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771722108381036544, '因为有了造口，我觉得我的生活不受我控制', '008001', 1, NULL, 1, '2024-07-16 13:18:01', 0);
INSERT INTO `record_problem` VALUES (1771722300232695808, '我不愿意参加社会活动', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771722920574451712, '我已经接受造口是我身体的一部分', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723059779207168, '我不能从有造口的打击中走出来', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723177479766016, '造口限制了我的活动范围', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723295910133760, '因为有了造口，我感到我永远是个病人', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723424394248192, '我总是在意我的造口袋是否会漏，会有气味和声音', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723581391241216, '我很感激，因为造口给了我新的生活', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723700341702656, '护理造口对我有困难', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723826330206208, '我对有造口感到很气愤', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771723947767889920, '尽管有造口，我也感到生活是有收获的', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771724056433917952, '我有信心护理好我的造口', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771724168841265152, '我总是对我的造口感到很焦虑', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771724283131854848, '因为有了造口，我觉得我的生命已经没有危险了', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1771724432272916480, '尽管有造口，我也能参加各种活动', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773533610666754048, '因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等），我经常刻意回避社交活动', '008001', 1, NULL, 1, NULL, 0);
INSERT INTO `record_problem` VALUES (1773533841982619648, '因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等），我在社交场合中常常感到不自在', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773534234590445568, '因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等），每当我在工作或其他场合，总感觉自己不被他们接受/认可', '008001', 1, NULL, NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773541668604215296, '疾病确诊后，我常因为治疗的相关因素（如外在身形改变、异味、造口等等）在人群面前感到羞怯/窘迫', '008001', 1, '2024-03-29 10:44:19', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773541823059460096, '因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等），我常常会躲开人群', '008001', 1, '2024-03-29 10:44:56', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773541948649504768, '我很少主动通过电话或其他网络方式与家人、亲戚、朋友进行深入交流', '008001', 1, '2024-03-29 10:45:26', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542071676829696, '当治疗过程中遇到困难时，我常感觉家人、亲戚、朋友不能成为我的依靠', '008001', 1, '2024-03-29 10:45:55', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542223296724992, '我常因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等）而感到被人冷落', '008001', 1, '2024-03-29 10:46:32', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542394655014912, '疾病确诊后，我经常感觉周围的人，因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等）对我不怎么友善', '008001', 1, '2024-03-29 10:47:12', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542513714528256, '我只关心疾病相关问题，生活中其他任何事情我都不感兴趣', '008001', 1, '2024-03-29 10:47:41', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542624163135488, '如今我经常有孤立无援之感', '008001', 1, '2024-03-29 10:48:07', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542749233086464, '如今单位、社区或村委会不能在我需要帮助时给予我帮助', '008001', 1, '2024-03-29 10:48:37', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542877054500864, '疾病确诊后，我经常觉得与周围的人没有共同话题可谈', '008001', 1, '2024-03-29 10:49:07', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773542993811341312, '疾病确诊后，我常感到自已毫无价值可言/生活也失去意义', '008001', 1, '2024-03-29 10:49:35', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773543128972787712, '疾病确诊后，我常感觉家人、亲戚、朋友中没有人很了解我', '008001', 1, '2024-03-29 10:50:07', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773543256278302720, '疾病确诊后因为治疗的相关因素（如外在身形改变、疲乏、异味、造口等），我常感到与其他人疏远了', '008001', 1, '2024-03-29 10:50:38', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773560535414079488, '我可以为管理我的健康负责', '008001', 1, '2024-03-29 11:59:17', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773560670873321472, '在自己的健康照护上采取主动的角色是决定健康和能力发挥的最重要因素', '008001', 1, '2024-03-29 11:59:50', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773560810870800384, '我有信心能够采取一些行动以助于预防或缓解一些症状或健康上的问题', '008001', 1, '2024-03-29 12:00:23', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773560943213674496, '我知道医生开立的每项处方药物的作用', '008001', 1, '2024-03-29 12:00:55', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561069684523008, '我有信心能分辨什么时候我需要去看医生以及什么时候我能够自行处理我的健康问题', '008001', 1, '2024-03-29 12:01:25', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561180674195456, '即使医护人员没有问及,我也有信心能够告诉他们我所在意的健康问题', '008001', 1, '2024-03-29 12:01:51', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561306872414208, '我有信心能够坚持我所需要的居家治疗', '008001', 1, '2024-03-29 12:02:21', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561418088579072, '我了解我健康问题的根源与起因', '008001', 1, '2024-03-29 12:02:48', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561525412429824, '我知道我对我的健康有不同的治疗选择', '008001', 1, '2024-03-29 12:03:13', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561645868646400, '我能持续的为我的健康而改变生活起居方式', '008001', 1, '2024-03-29 12:03:42', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561752806621184, '我知道如何避免让我的健康状况产生更多的问题', '008001', 1, '2024-03-29 12:04:08', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561869097893888, '我有信心在我的健康问题出现新状况时找到解决办法', '008001', 1, '2024-03-29 12:04:35', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1773561992116830208, '我有信心即使在压力困难下，能够维持在生活起居上如饮食运动等的改变', '008001', 1, '2024-03-29 12:05:05', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1810249378561130496, '做事时提不起劲或没有兴趣', '008001', 18, '2024-07-08 17:47:39', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1810249467618787328, '感到心情低落、沮丧或绝望', '008001', 1, '2024-07-08 17:48:01', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1810249736582725632, '入睡困难、睡不安稳或睡眠过多', '008001', 1, '2024-07-08 17:49:05', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1810249744866476032, '有不如死掉或用某种方式伤害自己的念头', '008001', 18, '2024-07-08 17:49:07', NULL, NULL, 0);
INSERT INTO `record_problem` VALUES (1905082570295607296, '对造口的反应', '008001', 1, '2025-03-27 10:20:54', NULL, '2025-03-27 10:20:54', 0);
INSERT INTO `record_problem` VALUES (1905083040674217984, '移除造口装置', '008001', 1, '2025-03-27 10:22:46', NULL, '2025-03-27 10:22:46', 0);
INSERT INTO `record_problem` VALUES (1905083326075633664, '测量造口径口', '008001', 1, '2025-03-27 10:23:54', NULL, '2025-03-27 10:23:54', 0);
INSERT INTO `record_problem` VALUES (1905083606984949760, '新造口装置中造口径口的校准', '008001', 1, '2025-03-27 10:25:01', NULL, '2025-03-27 10:25:01', 0);
INSERT INTO `record_problem` VALUES (1905083799281205248, '皮肤护理', '008001', 1, '2025-03-27 10:25:47', NULL, '2025-03-27 10:25:47', 0);
INSERT INTO `record_problem` VALUES (1905084005783568384, '安装新造口装置', '008001', 1, '2025-03-27 10:26:36', NULL, '2025-03-27 10:26:36', 0);
INSERT INTO `record_problem` VALUES (1905084156883369984, '排空程序（排空造口袋及固定／分离造口袋）', '008001', 1, '2025-03-27 10:27:12', NULL, '2025-03-27 10:27:12', 0);
INSERT INTO `record_problem` VALUES (1905093273295388672, '过去7天里，由于渗漏或者担心渗漏，我感到恐慌。', '008001', 1, '2025-03-27 11:03:26', NULL, '2025-03-27 11:03:25', 0);
INSERT INTO `record_problem` VALUES (1905093503369740288, '过去7天里，由于渗漏或者担心渗漏，我感到有压力。', '008001', 1, '2025-03-27 11:04:21', NULL, '2025-03-27 11:04:20', 0);
INSERT INTO `record_problem` VALUES (1905093660853272576, '过去7天里，由于渗漏或者担心渗漏，我害怕再发生渗漏。', '008001', 1, '2025-03-27 11:04:58', NULL, '2025-03-27 11:04:58', 0);
INSERT INTO `record_problem` VALUES (1905093802163568640, '过去7天里，由于渗漏或者担心渗漏，我感到担心。', '008001', 1, '2025-03-27 11:05:32', NULL, '2025-03-27 11:05:32', 0);
INSERT INTO `record_problem` VALUES (1905093927279656960, '过去7天里，由于渗漏或者担心渗漏，我感到沮丧。', '008001', 1, '2025-03-27 11:06:02', NULL, '2025-03-27 11:06:01', 0);
INSERT INTO `record_problem` VALUES (1905094054174130176, '过去7天里，由于渗漏或者担心渗漏，我感到尴尬。', '008001', 1, '2025-03-27 11:06:32', NULL, '2025-03-27 11:06:32', 0);
INSERT INTO `record_problem` VALUES (1905094198542073856, '过去7天里，由于渗漏或者担心渗漏，我担心造口发生渗漏。', '008001', 1, '2025-03-27 11:07:07', NULL, '2025-03-27 11:07:06', 0);
INSERT INTO `record_problem` VALUES (1905094351348957184, '过去7天里，由于渗漏或者担心渗漏，我不能入睡。', '008001', 1, '2025-03-27 11:07:43', NULL, '2025-03-27 11:07:42', 0);
INSERT INTO `record_problem` VALUES (1905094572690767872, '过去7天里，由于渗漏或者担心渗漏，我半夜醒来检查造口袋。', '008001', 1, '2025-03-27 11:08:36', NULL, '2025-03-27 11:08:35', 0);
INSERT INTO `record_problem` VALUES (1905094696380792832, '过去7天里，由于渗漏或者担心渗漏，我检查造口袋是否有渗漏。', '008001', 1, '2025-03-27 11:09:05', NULL, '2025-03-27 11:09:05', 0);
INSERT INTO `record_problem` VALUES (1905094915130523648, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我呆在家里。', '008001', 1, '2025-03-27 11:09:57', NULL, '2025-03-27 11:09:57', 0);
INSERT INTO `record_problem` VALUES (1905095064565186560, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我不能做轻度活动。', '008001', 1, '2025-03-27 11:10:33', NULL, '2025-03-27 11:10:33', 0);
INSERT INTO `record_problem` VALUES (1905095218361925632, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我改变计划。', '008001', 1, '2025-03-27 11:11:10', NULL, '2025-03-27 11:11:09', 0);
INSERT INTO `record_problem` VALUES (1905095369415589888, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我无法出去和家人或朋友见面。', '008001', 1, '2025-03-27 11:11:46', NULL, '2025-03-27 11:11:45', 0);
INSERT INTO `record_problem` VALUES (1905095512034508800, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我避免和家人或朋友有亲密的身体接触。', '008001', 1, '2025-03-27 11:12:20', NULL, '2025-03-27 11:12:19', 0);
INSERT INTO `record_problem` VALUES (1905095658906451968, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我不想主动去见其他人。', '008001', 1, '2025-03-27 11:12:55', NULL, '2025-03-27 11:12:54', 0);
INSERT INTO `record_problem` VALUES (1905095820609454080, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我回避其他人。', '008001', 1, '2025-03-27 11:13:33', NULL, '2025-03-27 11:13:33', 0);
INSERT INTO `record_problem` VALUES (1905095958140682240, '当您想到造口袋或造口可能发生渗漏时，这些对您的生活影响如何？我尽量避免结识新朋友。', '008001', 1, '2025-03-27 11:14:06', NULL, '2025-03-27 11:14:06', 0);
INSERT INTO `record_problem` VALUES (1905096126667816960, '当您想到造口袋或造口可能发生渗漏时，它对您应对能力影响如何？我觉得一切都在掌握之中。', '008001', 1, '2025-03-27 11:14:46', NULL, '2025-03-27 11:14:46', 0);
INSERT INTO `record_problem` VALUES (1905096257517518848, '当您想到造口袋或造口可能发生渗漏时，它对您应对能力影响如何？我能够应付。', '008001', 1, '2025-03-27 11:15:17', NULL, '2025-03-27 11:15:17', 0);
INSERT INTO `record_problem` VALUES (1905096364740706304, '当您想到造口袋或造口可能发生渗漏时，它对您应对能力影响如何？我感到平静。', '008001', 1, '2025-03-27 11:15:43', NULL, '2025-03-27 11:15:42', 0);
INSERT INTO `record_problem` VALUES (1905096489005350912, '当您想到造口袋或造口可能发生渗漏时，它对您应对能力影响如何？我像往常一样和朋友见面。', '008001', 1, '2025-03-27 11:16:13', NULL, '2025-03-27 11:16:12', 0);
INSERT INTO `record_problem` VALUES (1915299485911744512, '气温', '008002', 106, '2025-04-24 14:59:17', NULL, '2025-04-24 14:59:16', 0);
INSERT INTO `record_problem` VALUES (1916060807515471872, '性别', '008001', 1, '2025-04-26 17:24:30', 1, '2025-05-01 16:53:28', 0);
INSERT INTO `record_problem` VALUES (1916065031083130880, '是否进行术前造口定位', '008001', 106, '2025-04-26 17:41:17', NULL, '2025-04-26 17:41:16', 0);
INSERT INTO `record_problem` VALUES (1916066522678296576, '是否使用造口产品（如防漏膏、造口腹带等）', '008001', 106, '2025-04-26 17:47:12', NULL, '2025-04-26 17:47:12', 0);
INSERT INTO `record_problem` VALUES (1916067294186962944, '常居住地一周最高气温（摄氏度）', '008002', 106, '2025-04-26 17:50:16', NULL, '2025-04-26 17:50:16', 0);
INSERT INTO `record_problem` VALUES (1916698170134495232, '身高（cm）', '008002', 1, '2025-04-28 11:37:09', NULL, '2025-04-28 11:37:08', 0);
INSERT INTO `record_problem` VALUES (1916698540353126400, '1.	对造口的反应', '008001', 1, '2025-04-28 11:38:37', NULL, '2025-04-28 11:38:37', 0);
INSERT INTO `record_problem` VALUES (1917864420780933120, '年龄（岁）', '008002', 1, '2025-05-01 16:51:25', NULL, '2025-05-01 16:51:24', 0);
INSERT INTO `record_problem` VALUES (1917864583406682112, '体重（kg）', '008002', 1, '2025-05-01 16:52:04', NULL, '2025-05-01 16:52:03', 0);

-- ----------------------------
-- Table structure for record_template
-- ----------------------------
DROP TABLE IF EXISTS `record_template`;
CREATE TABLE `record_template`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '问卷标题',
  `desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '问卷描述',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '问卷类型：默认型，临时型',
  `create_user_id` int NOT NULL COMMENT '创建者id【护士id】',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改者id',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '问卷状态，1启用，0停用',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1905137081819201537 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '随访问卷模板表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of record_template
-- ----------------------------
INSERT INTO `record_template` VALUES (1771866699482660864, 'OAI-20量表', 'OAI-20量表', '003001', 1, NULL, NULL, NULL, 0, 1);
INSERT INTO `record_template` VALUES (1773558628339548160, '结直肠癌幸存者社会疏离感测评量表', '结直肠癌幸存者社会疏离感测评量表', '003001', 1, NULL, NULL, NULL, 0, 1);
INSERT INTO `record_template` VALUES (1773562742263906304, '患者积极度量表(PAM)', '患者积极度量表(PAM)', '003001', 1, NULL, NULL, NULL, 0, 1);
INSERT INTO `record_template` VALUES (1810250708025475072, '抑郁自评量表试', '抑郁自评', '003001', 1, NULL, NULL, '2024-07-16 13:20:12', 0, 1);
INSERT INTO `record_template` VALUES (1905085146785251328, '造瘘病人自我护理能力评价表', '量表包括７个条目，每个条目采用４级评分法评分（０分～３分），０分表示病人完全依赖护士进行护理，１分表示病人参与到造瘘的护理但需要护士的协助，２分表示病人需要护士的口头指导完成造瘘护理，３分表示病人能独立进行造瘘的护理。总分０分～２１分，得分越高，病人造瘘自我护理能力越高。该量表为他评量表，由专业护士对病人造瘘的护理技能进行评估。', '003001', 1, '2025-03-27 10:31:08', NULL, '2025-04-30 15:56:24', 0, 1);
INSERT INTO `record_template` VALUES (1905098763479941120, '中文版肠造口渗漏负担评估量表', '情绪影响、日常及社会活动、应对和控制情况', '003001', 1, '2025-03-27 11:25:14', NULL, '2025-04-30 15:56:24', 0, 1);
INSERT INTO `record_template` VALUES (1905137081819201536, '一般资料问卷调查内容', '一般资料问卷调查内容', '003001', 1, '2025-03-27 13:57:30', 1, '2025-04-28 15:57:35', 0, 1);

-- ----------------------------
-- Table structure for record_template_relevance_problem
-- ----------------------------
DROP TABLE IF EXISTS `record_template_relevance_problem`;
CREATE TABLE `record_template_relevance_problem`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `template_id` bigint NOT NULL COMMENT '问卷模板id',
  `problem_id` bigint NOT NULL COMMENT '问卷问题id',
  `nurse_id` int NOT NULL COMMENT '创建者id【护士id】',
  `seat` int NOT NULL COMMENT '问题位置',
  `score` int NULL DEFAULT NULL COMMENT '问题分数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 260 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '问卷模板和问题关联表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of record_template_relevance_problem
-- ----------------------------
INSERT INTO `record_template_relevance_problem` VALUES (1, 1771866699482660864, 1771721738837688320, 1, 1, 5);
INSERT INTO `record_template_relevance_problem` VALUES (2, 1771866699482660864, 1771723177479766016, 1, 2, 5);
INSERT INTO `record_template_relevance_problem` VALUES (3, 1771866699482660864, 1771723700341702656, 1, 3, 5);
INSERT INTO `record_template_relevance_problem` VALUES (4, 1771866699482660864, 1771721920987922432, 1, 4, 5);
INSERT INTO `record_template_relevance_problem` VALUES (5, 1771866699482660864, 1771724056433917952, 1, 5, 5);
INSERT INTO `record_template_relevance_problem` VALUES (6, 1771866699482660864, 1771724168841265152, 1, 6, 5);
INSERT INTO `record_template_relevance_problem` VALUES (7, 1771866699482660864, 1771723424394248192, 1, 7, 5);
INSERT INTO `record_template_relevance_problem` VALUES (8, 1771866699482660864, 1771723581391241216, 1, 8, 5);
INSERT INTO `record_template_relevance_problem` VALUES (9, 1771866699482660864, 1771722920574451712, 1, 9, 5);
INSERT INTO `record_template_relevance_problem` VALUES (10, 1771866699482660864, 1771723826330206208, 1, 10, 5);
INSERT INTO `record_template_relevance_problem` VALUES (11, 1771866699482660864, 1771721582998323200, 1, 11, 5);
INSERT INTO `record_template_relevance_problem` VALUES (12, 1771866699482660864, 1771723059779207168, 1, 12, 5);
INSERT INTO `record_template_relevance_problem` VALUES (13, 1771866699482660864, 1771720827360903168, 1, 13, 5);
INSERT INTO `record_template_relevance_problem` VALUES (14, 1771866699482660864, 1771722300232695808, 1, 14, 5);
INSERT INTO `record_template_relevance_problem` VALUES (15, 1771866699482660864, 1771724432272916480, 1, 15, 5);
INSERT INTO `record_template_relevance_problem` VALUES (16, 1771866699482660864, 1771723947767889920, 1, 16, 5);
INSERT INTO `record_template_relevance_problem` VALUES (17, 1771866699482660864, 1771722108381036544, 1, 17, 5);
INSERT INTO `record_template_relevance_problem` VALUES (18, 1771866699482660864, 1771724283131854848, 1, 18, 5);
INSERT INTO `record_template_relevance_problem` VALUES (19, 1771866699482660864, 1771723295910133760, 1, 19, 5);
INSERT INTO `record_template_relevance_problem` VALUES (20, 1771866699482660864, 1771721256266235904, 1, 20, 5);
INSERT INTO `record_template_relevance_problem` VALUES (21, 1773558628339548160, 1773533610666754048, 1, 1, 6);
INSERT INTO `record_template_relevance_problem` VALUES (22, 1773558628339548160, 1773533841982619648, 1, 2, 6);
INSERT INTO `record_template_relevance_problem` VALUES (23, 1773558628339548160, 1773534234590445568, 1, 3, 6);
INSERT INTO `record_template_relevance_problem` VALUES (24, 1773558628339548160, 1773541668604215296, 1, 4, 6);
INSERT INTO `record_template_relevance_problem` VALUES (25, 1773558628339548160, 1773541823059460096, 1, 5, 6);
INSERT INTO `record_template_relevance_problem` VALUES (26, 1773558628339548160, 1773541948649504768, 1, 6, 6);
INSERT INTO `record_template_relevance_problem` VALUES (27, 1773558628339548160, 1773542071676829696, 1, 7, 6);
INSERT INTO `record_template_relevance_problem` VALUES (28, 1773558628339548160, 1773542223296724992, 1, 8, 6);
INSERT INTO `record_template_relevance_problem` VALUES (29, 1773558628339548160, 1773542394655014912, 1, 9, 6);
INSERT INTO `record_template_relevance_problem` VALUES (30, 1773558628339548160, 1773542513714528256, 1, 10, 6);
INSERT INTO `record_template_relevance_problem` VALUES (31, 1773558628339548160, 1773542624163135488, 1, 11, 6);
INSERT INTO `record_template_relevance_problem` VALUES (32, 1773558628339548160, 1773542749233086464, 1, 12, 6);
INSERT INTO `record_template_relevance_problem` VALUES (33, 1773558628339548160, 1773542877054500864, 1, 13, 6);
INSERT INTO `record_template_relevance_problem` VALUES (34, 1773558628339548160, 1773542993811341312, 1, 14, 6);
INSERT INTO `record_template_relevance_problem` VALUES (35, 1773558628339548160, 1773543128972787712, 1, 15, 6);
INSERT INTO `record_template_relevance_problem` VALUES (36, 1773558628339548160, 1773543256278302720, 1, 16, 6);
INSERT INTO `record_template_relevance_problem` VALUES (37, 1773562742263906304, 1773560535414079488, 1, 1, 7);
INSERT INTO `record_template_relevance_problem` VALUES (38, 1773562742263906304, 1773560670873321472, 1, 2, 7);
INSERT INTO `record_template_relevance_problem` VALUES (39, 1773562742263906304, 1773560810870800384, 1, 3, 7);
INSERT INTO `record_template_relevance_problem` VALUES (40, 1773562742263906304, 1773560943213674496, 1, 4, 7);
INSERT INTO `record_template_relevance_problem` VALUES (41, 1773562742263906304, 1773561069684523008, 1, 5, 7);
INSERT INTO `record_template_relevance_problem` VALUES (42, 1773562742263906304, 1773561180674195456, 1, 6, 7);
INSERT INTO `record_template_relevance_problem` VALUES (43, 1773562742263906304, 1773561306872414208, 1, 7, 7);
INSERT INTO `record_template_relevance_problem` VALUES (44, 1773562742263906304, 1773561418088579072, 1, 8, 7);
INSERT INTO `record_template_relevance_problem` VALUES (45, 1773562742263906304, 1773561525412429824, 1, 9, 7);
INSERT INTO `record_template_relevance_problem` VALUES (46, 1773562742263906304, 1773561645868646400, 1, 10, 7);
INSERT INTO `record_template_relevance_problem` VALUES (47, 1773562742263906304, 1773561752806621184, 1, 11, 7);
INSERT INTO `record_template_relevance_problem` VALUES (48, 1773562742263906304, 1773561869097893888, 1, 12, 7);
INSERT INTO `record_template_relevance_problem` VALUES (49, 1773562742263906304, 1773561992116830208, 1, 13, 7);
INSERT INTO `record_template_relevance_problem` VALUES (50, 1810250708025475072, 1810249378561130496, 18, 1, 1);
INSERT INTO `record_template_relevance_problem` VALUES (51, 1810250708025475072, 1810249467618787328, 18, 2, 2);
INSERT INTO `record_template_relevance_problem` VALUES (52, 1810250708025475072, 1810249736582725632, 18, 3, 3);
INSERT INTO `record_template_relevance_problem` VALUES (53, 1810250708025475072, 1771723177479766016, 18, 4, 1);
INSERT INTO `record_template_relevance_problem` VALUES (54, 1810250708025475072, 1771721738837688320, 18, 5, 1);
INSERT INTO `record_template_relevance_problem` VALUES (55, 1810250708025475072, 1773542877054500864, 18, 6, 1);
INSERT INTO `record_template_relevance_problem` VALUES (56, 1905085146785251328, 1905082570295607296, 1, 1, 3);
INSERT INTO `record_template_relevance_problem` VALUES (57, 1905085146785251328, 1905083040674217984, 1, 2, 3);
INSERT INTO `record_template_relevance_problem` VALUES (58, 1905085146785251328, 1905083326075633664, 1, 3, 3);
INSERT INTO `record_template_relevance_problem` VALUES (59, 1905085146785251328, 1905083606984949760, 1, 4, 3);
INSERT INTO `record_template_relevance_problem` VALUES (60, 1905085146785251328, 1905083799281205248, 1, 5, 3);
INSERT INTO `record_template_relevance_problem` VALUES (61, 1905085146785251328, 1905084005783568384, 1, 6, 3);
INSERT INTO `record_template_relevance_problem` VALUES (62, 1905085146785251328, 1905084156883369984, 1, 7, 3);
INSERT INTO `record_template_relevance_problem` VALUES (67, 1905098763479941120, 1905093273295388672, 1, 5, 4);
INSERT INTO `record_template_relevance_problem` VALUES (68, 1905098763479941120, 1905093503369740288, 1, 6, 4);
INSERT INTO `record_template_relevance_problem` VALUES (69, 1905098763479941120, 1905093660853272576, 1, 7, 4);
INSERT INTO `record_template_relevance_problem` VALUES (70, 1905098763479941120, 1905093802163568640, 1, 8, 4);
INSERT INTO `record_template_relevance_problem` VALUES (71, 1905098763479941120, 1905093927279656960, 1, 9, 4);
INSERT INTO `record_template_relevance_problem` VALUES (72, 1905098763479941120, 1905094054174130176, 1, 10, 4);
INSERT INTO `record_template_relevance_problem` VALUES (73, 1905098763479941120, 1905094198542073856, 1, 11, 4);
INSERT INTO `record_template_relevance_problem` VALUES (74, 1905098763479941120, 1905094351348957184, 1, 12, 4);
INSERT INTO `record_template_relevance_problem` VALUES (75, 1905098763479941120, 1905094572690767872, 1, 13, 4);
INSERT INTO `record_template_relevance_problem` VALUES (76, 1905098763479941120, 1905094696380792832, 1, 14, 4);
INSERT INTO `record_template_relevance_problem` VALUES (77, 1905098763479941120, 1905094915130523648, 1, 15, 4);
INSERT INTO `record_template_relevance_problem` VALUES (78, 1905098763479941120, 1905095064565186560, 1, 16, 4);
INSERT INTO `record_template_relevance_problem` VALUES (79, 1905098763479941120, 1905095218361925632, 1, 17, 4);
INSERT INTO `record_template_relevance_problem` VALUES (80, 1905098763479941120, 1905095369415589888, 1, 18, 4);
INSERT INTO `record_template_relevance_problem` VALUES (81, 1905098763479941120, 1905095512034508800, 1, 19, 4);
INSERT INTO `record_template_relevance_problem` VALUES (82, 1905098763479941120, 1905095658906451968, 1, 20, 4);
INSERT INTO `record_template_relevance_problem` VALUES (83, 1905098763479941120, 1905095820609454080, 1, 21, 4);
INSERT INTO `record_template_relevance_problem` VALUES (84, 1905098763479941120, 1905095958140682240, 1, 22, 4);
INSERT INTO `record_template_relevance_problem` VALUES (85, 1905098763479941120, 1905096126667816960, 1, 23, 4);
INSERT INTO `record_template_relevance_problem` VALUES (86, 1905098763479941120, 1905096257517518848, 1, 24, 4);
INSERT INTO `record_template_relevance_problem` VALUES (87, 1905098763479941120, 1905096364740706304, 1, 25, 4);
INSERT INTO `record_template_relevance_problem` VALUES (88, 1905098763479941120, 1905096489005350912, 1, 26, 4);
INSERT INTO `record_template_relevance_problem` VALUES (259, 1905137081819201536, 1916698170134495232, 1, 1, 0);

-- ----------------------------
-- Table structure for record_write_content
-- ----------------------------
DROP TABLE IF EXISTS `record_write_content`;
CREATE TABLE `record_write_content`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `bind_template` bigint NULL DEFAULT NULL,
  `bind_problem` bigint NULL DEFAULT NULL,
  `bind_option` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '选择题选项id【以-划分】',
  `bind_record` int NOT NULL COMMENT '绑定的随访记录id',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '简答题填写内容',
  `create_user_id` int NOT NULL COMMENT '创建者【护士id】',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user_id` int NULL DEFAULT NULL COMMENT '修改者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `version` int NOT NULL DEFAULT 0 COMMENT '版本号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 70 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '患者填写情况表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of record_write_content
-- ----------------------------
INSERT INTO `record_write_content` VALUES (1, 1771866699482660864, 1771720827360903168, '10', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (2, 1771866699482660864, 1771723581391241216, '70', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (3, 1771866699482660864, 1771723177479766016, '55', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (4, 1771866699482660864, 1771723424394248192, '66', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (5, 1771866699482660864, 1771723700341702656, '74', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (6, 1771866699482660864, 1771723295910133760, '62', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (7, 1771866699482660864, 1771721920987922432, '30', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (8, 1771866699482660864, 1771723059779207168, '50', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (9, 1771866699482660864, 1771722108381036544, '37', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (10, 1771866699482660864, 1771724168841265152, '95', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (11, 1771866699482660864, 1771721256266235904, '13', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (12, 1771866699482660864, 1771724283131854848, '102', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (13, 1771866699482660864, 1771724432272916480, '106', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (14, 1771866699482660864, 1771722920574451712, '44', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (15, 1771866699482660864, 1771721582998323200, '20', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (16, 1771866699482660864, 1771724056433917952, '89', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (17, 1771866699482660864, 1771723826330206208, '80', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (18, 1771866699482660864, 1771721738837688320, '23', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (19, 1771866699482660864, 1771723947767889920, '86', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (20, 1771866699482660864, 1771722300232695808, '40', 10, NULL, 106, '2024-07-17 16:19:03', 106, '2024-07-18 13:32:50', 0);
INSERT INTO `record_write_content` VALUES (21, 1773558628339548160, 1773542624163135488, '159', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (22, 1773558628339548160, 1773542071676829696, '139', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (23, 1773558628339548160, 1773534234590445568, '119', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (24, 1773558628339548160, 1773542749233086464, '164', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (25, 1773558628339548160, 1773542877054500864, '169', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (26, 1773558628339548160, 1773543128972787712, '179', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (27, 1773558628339548160, 1773542993811341312, '174', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (28, 1773558628339548160, 1773543256278302720, '187', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (29, 1773558628339548160, 1773533610666754048, '109', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (30, 1773558628339548160, 1773542394655014912, '149', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (31, 1773558628339548160, 1773541823059460096, '129', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (32, 1773558628339548160, 1773542513714528256, '154', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (33, 1773558628339548160, 1773541668604215296, '124', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (34, 1773558628339548160, 1773542223296724992, '144', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (35, 1773558628339548160, 1773541948649504768, '134', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (36, 1773558628339548160, 1773533841982619648, '114', 12, NULL, 106, '2024-07-17 16:21:23', 106, '2024-07-17 16:23:29', 0);
INSERT INTO `record_write_content` VALUES (37, 1773562742263906304, 1773561869097893888, '244', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (38, 1773562742263906304, 1773561525412429824, '229', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (39, 1773562742263906304, 1773561180674195456, '214', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (40, 1773562742263906304, 1773561992116830208, '249', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (41, 1773562742263906304, 1773561306872414208, '219', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (42, 1773562742263906304, 1773561645868646400, '234', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (43, 1773562742263906304, 1773560670873321472, '194', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (44, 1773562742263906304, 1773560810870800384, '199', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (45, 1773562742263906304, 1773560535414079488, '189', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (46, 1773562742263906304, 1773561418088579072, '224', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (47, 1773562742263906304, 1773560943213674496, '204', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (48, 1773562742263906304, 1773561752806621184, '239', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (49, 1773562742263906304, 1773561069684523008, '209', 13, NULL, 106, '2024-07-17 16:24:25', NULL, '2024-07-17 16:24:25', 0);
INSERT INTO `record_write_content` VALUES (50, 1771866699482660864, 1771720827360903168, '12', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (51, 1771866699482660864, 1771723581391241216, '72', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (52, 1771866699482660864, 1771723177479766016, '53', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (53, 1771866699482660864, 1771723424394248192, '63', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (54, 1771866699482660864, 1771723700341702656, '75', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (55, 1771866699482660864, 1771723295910133760, '60', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (56, 1771866699482660864, 1771721920987922432, '31', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (57, 1771866699482660864, 1771723059779207168, '51', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (58, 1771866699482660864, 1771722108381036544, '35', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (59, 1771866699482660864, 1771724168841265152, '95', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (60, 1771866699482660864, 1771721256266235904, '14', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (61, 1771866699482660864, 1771724283131854848, '101', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (62, 1771866699482660864, 1771724432272916480, '104', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (63, 1771866699482660864, 1771722920574451712, '44', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (64, 1771866699482660864, 1771721582998323200, '21', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (65, 1771866699482660864, 1771724056433917952, '89', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (66, 1771866699482660864, 1771723826330206208, '79', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (67, 1771866699482660864, 1771721738837688320, '24', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (68, 1771866699482660864, 1771723947767889920, '84', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);
INSERT INTO `record_write_content` VALUES (69, 1771866699482660864, 1771722300232695808, '41', 33, NULL, 157, '2025-04-26 20:46:04', NULL, '2025-04-26 20:46:04', 0);

SET FOREIGN_KEY_CHECKS = 1;
