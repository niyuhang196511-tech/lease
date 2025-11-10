package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serial;

/**
 * @author 28304
 * @date 2025/11/2
 * @description 支付方式管理
 * <p>
 * CREATE TABLE `payment_type` (
 * `id` bigint NOT NULL AUTO_INCREMENT,
 * `name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '付款方式名称',
 * `pay_month_count` int DEFAULT NULL COMMENT '每次支付租期数',
 * `additional_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '付费说明',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT (0),
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='支付方式表';
 */
@Schema(description = "支付方式管理")
@TableName(value = "payment_type")
@Data
@Builder
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PaymentType extends BaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "付款方式名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "每次支付租期数")
    @TableField(value = "pay_month_count")
    private Integer payMonthCount;

    @Schema(description = "付费说明")
    @TableField(value = "additional_info")
    private String additionalInfo;
}
