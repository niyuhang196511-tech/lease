package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 *
 * CREATE TABLE `room_payment_type` (
 *   `id` bigint NOT NULL AUTO_INCREMENT,
 *   `room_id` bigint DEFAULT NULL COMMENT '房间id',
 *   `payment_type_id` bigint DEFAULT NULL COMMENT '支付类型id',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=185 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='房间&支付方式关联表';
 */
@Schema(description = "房间支付方式关联实体")
@TableName("room_payment_type")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoomPaymentType extends BaseEntity{
    @Schema(description = "房间id")
    private Long roomId;

    @Schema(description = "支付类型id")
    private Long paymentTypeId;
}
