package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nyh.lease.model.enums.BaseStatus;
import com.nyh.lease.model.enums.SystemUserType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/11
 * @description CREATE TABLE `system_user` (
 * `id` bigint NOT NULL AUTO_INCREMENT COMMENT '员工id',
 * `username` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '用户名',
 * `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '密码',
 * `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '姓名',
 * `type` tinyint DEFAULT NULL COMMENT '用户类型',
 * `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '手机号码',
 * `avatar_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '头像地址',
 * `additional_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注信息',
 * `post_id` bigint DEFAULT NULL COMMENT '岗位id',
 * `status` tinyint DEFAULT NULL COMMENT '账号状态',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='员工信息表';
 */
@Schema(description = "系统用户实体")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SystemUser extends BaseEntity {
    @Schema(description = "用户名")
    private String username;

    @Schema(description = "密码")
    @JsonIgnore
    @TableField(select = false)
    private String password;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "用户类型")
    private SystemUserType type;

    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "头像地址")
    private String avatarUrl;

    @Schema(description = "备注信息")
    private String additionalInfo;

    @Schema(description = "岗位id")
    private Long postId;

    @Schema(description = "账号状态")
    private BaseStatus status;
}
