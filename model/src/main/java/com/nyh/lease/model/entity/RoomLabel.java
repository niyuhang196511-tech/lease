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
 * CREATE TABLE `room_label` (
 *   `id` bigint NOT NULL AUTO_INCREMENT,
 *   `room_id` bigint DEFAULT NULL COMMENT '房间id',
 *   `label_id` bigint DEFAULT NULL COMMENT '标签id',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=135 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='房间&标签关联表';
 */
@Schema(description = "房间标签")
@TableName("room_label")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoomLabel extends BaseEntity{
    @Schema(description = "房间id")
    @TableField("room_id")
    private Long roomId;

    @Schema(description = "标签id")
    @TableField("label_id")
    private Long labelId;
}
