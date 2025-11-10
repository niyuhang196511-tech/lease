package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&配套关联表
 * <p>
 * CREATE TABLE `apartment_facility` (
 * `id` bigint NOT NULL AUTO_INCREMENT,
 * `apartment_id` bigint DEFAULT NULL COMMENT '公寓id',
 * `facility_id` bigint DEFAULT NULL COMMENT '设施id',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=231 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='公寓&配套关联表';
 */
@Schema(description = "公寓&配套关联表")
@TableName("apartment_facility")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApartmentFacility extends BaseEntity {
    @Schema(description = "公寓id")
    @TableField("apartment_id")
    private Long apartmentId;

    @Schema(description = "设施id")
    @TableField("facility_id")
    private Long facilityId;
}
