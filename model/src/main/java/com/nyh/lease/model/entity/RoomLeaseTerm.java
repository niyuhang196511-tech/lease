package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 *
 * CREATE TABLE `room_lease_term` (
 *   `id` bigint NOT NULL AUTO_INCREMENT,
 *   `room_id` bigint DEFAULT NULL COMMENT '房间id',
 *   `lease_term_id` bigint DEFAULT NULL COMMENT '租期id',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=186 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='房间租期管理表';
 */
@Schema(description = "房间关联租期实体类")
@TableName("room_lease_term")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoomLeaseTerm extends BaseEntity{
    @Schema(description = "房间id")
    @TableField("room_id")
    private Long roomId;

    @Schema(description = "租期id")
    @TableField("lease_term_id")
    private Long leaseTermId;
}
