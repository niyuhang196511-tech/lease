package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/2
 * @description 租期管理
 * <p>
 * CREATE TABLE `lease_term` (
 * `id` bigint NOT NULL AUTO_INCREMENT,
 * `month_count` int DEFAULT NULL COMMENT '租期',
 * `unit` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '租期单位',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='租期';
 */
@Schema(description = "租期管理")
@TableName("lease_term")
@Data
@Builder
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LeaseTerm extends BaseEntity {
    @Schema(description = "租期")
    @TableField("month_count")
    private Integer monthCount;

    @Schema(description = "租期单位")
    @TableField("unit")
    private String unit;

}
