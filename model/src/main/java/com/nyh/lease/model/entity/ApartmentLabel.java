package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&标签关联表
 * <p>
 * CREATE TABLE `apartment_label` (
 * `id` bigint NOT NULL AUTO_INCREMENT,
 * `apartment_id` bigint DEFAULT NULL COMMENT '公寓id',
 * `label_id` bigint DEFAULT NULL COMMENT '标签id',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=137 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='公寓标签关联表';
 */
@Schema(description = "公寓&标签关联表")
@TableName("apartment_label")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApartmentLabel extends BaseEntity {

    @Schema(description = "公寓id")
    @TableField("apartment_id")
    private Long apartmentId;

    @Schema(description = "标签id")
    @TableField("label_id")
    private Long labelId;
}
