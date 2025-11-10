package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 *
 * CREATE TABLE `room_info` (
 *   `id` bigint NOT NULL AUTO_INCREMENT COMMENT '房间id',
 *   `room_number` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '房间号',
 *   `rent` decimal(16,2) DEFAULT NULL COMMENT '租金（元/月）',
 *   `apartment_id` bigint DEFAULT NULL COMMENT '所属公寓id',
 *   `is_release` tinyint DEFAULT NULL COMMENT '是否发布',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='房间信息表';
 */
@Schema(description = "房间信息")
@TableName("room_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoomInfo extends BaseEntity {
    @Schema(description = "房间号")
    private String roomNumber;

    @Schema(description = "租金（元/月）")
    private Double rent;

    @Schema(description = "所属公寓id")
    private Long apartmentId;

    @Schema(description = "是否发布")
    private Boolean isRelease;
}
