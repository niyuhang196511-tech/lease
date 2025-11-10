package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.nyh.lease.model.enums.AppointmentStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/10
 * @description CREATE TABLE `view_appointment` (
 * `id` bigint NOT NULL AUTO_INCREMENT COMMENT '预约id',
 * `user_id` bigint DEFAULT NULL COMMENT '用户id',
 * `name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '用户姓名',
 * `phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '用户手机号码',
 * `apartment_id` int DEFAULT NULL COMMENT '公寓id',
 * `appointment_time` timestamp NULL DEFAULT NULL COMMENT '预约时间',
 * `additional_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注信息',
 * `appointment_status` tinyint DEFAULT NULL COMMENT '预约状态（1:待看房，2:已取消，3已看房）',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='预约看房信息表';
 */
@Schema(description = "预约看房信息视图实体")
@TableName("value_appointment")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ViewAppointment extends BaseEntity {
    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户姓名")
    private String name;

    @Schema(description = "用户手机号码")
    private String phone;

    @Schema(description = "公寓ID")
    private Integer apartmentId;

    @Schema(description = "预约时间")
    private String appointmentTime;

    @Schema(description = "备注信息")
    private String additionalInfo;

    @Schema(description = "预约状态（1:待看房，2:已取消，3已看房）")
    private AppointmentStatus appointmentStatus;
}
