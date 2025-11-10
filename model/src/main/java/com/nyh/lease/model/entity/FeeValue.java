package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/4
 * @description 杂费基本属性值
 *
 * CREATE TABLE `fee_value` (
 *   `id` bigint NOT NULL AUTO_INCREMENT,
 *   `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '费用value',
 *   `unit` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '收费单位',
 *   `fee_key_id` bigint DEFAULT NULL COMMENT '费用所对的fee_key',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='杂项费用值表';
 */
@Schema(description = "杂费基本属性值")
@TableName("fee_value")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FeeValue extends BaseEntity {
    @Schema(description = "费用value")
    @TableField("name")
    private String name;

    @Schema(description = "收费单位")
    @TableField("unit")
    private String unit;

    @Schema(description = "费用所对的fee_key")
    @TableField("fee_key_id")
    private Long feeKeyId;
}
