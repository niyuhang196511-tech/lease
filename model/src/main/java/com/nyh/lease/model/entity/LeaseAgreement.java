package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 *
 * CREATE TABLE `lease_agreement` (
 *   `id` bigint NOT NULL AUTO_INCREMENT COMMENT '租约id',
 *   `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '承租人手机号码',
 *   `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '承租人姓名',
 *   `identification_number` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '承租人身份证号码',
 *   `apartment_id` bigint DEFAULT NULL COMMENT '签约公寓id',
 *   `room_id` bigint unsigned DEFAULT NULL COMMENT '签约房间id',
 *   `lease_start_date` date DEFAULT NULL COMMENT '租约开始日期',
 *   `lease_end_date` date DEFAULT NULL COMMENT '租约结束日期',
 *   `lease_term_id` bigint DEFAULT NULL COMMENT '租期id',
 *   `rent` decimal(16,2) DEFAULT NULL COMMENT '租金（元/月）',
 *   `deposit` decimal(16,2) DEFAULT NULL COMMENT '押金（元）',
 *   `payment_type_id` bigint DEFAULT NULL COMMENT '支付类型id\r\n',
 *   `status` tinyint DEFAULT NULL COMMENT '租约状态（1:签约待确认，2:已签约，3:已取消，4:已到期，5:退租待确认，6:已退租，7:续约待确认）',
 *   `source_type` tinyint DEFAULT NULL COMMENT '租约来源（1:新签，2:续约）',
 *   `additional_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注信息',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='租约信息表';
 */
@Schema(description = "租约信息")
@TableName("lease_agreement")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LeaseAgreement extends BaseEntity {

    @Schema(description = "承租人手机号码")
    private String phone;

    @Schema(description = "承租人姓名")
    private String name;

    @Schema(description = "承租人身份证号码")
    private String identificationNumber;

    @Schema(description = "签约公寓id")
    private Long apartmentId;

    @Schema(description = "签约房间id")
    private Long roomId;

    @Schema(description = "租约开始日期")
    private String leaseStartDate;

    @Schema(description = "租约结束日期")
    private String leaseEndDate;

    @Schema(description = "租期id")
    private Long leaseTermId;

    @Schema(description = "租金（元/月）")
    private Double rent;

    @Schema(description = "押金（元）")
    private Double deposit;

    @Schema(description = "支付类型id")
    private Long paymentTypeId;

    @Schema(description = "租约状态（1:签约待确认，2:已签约，3:已取消，4:已到期，5:退租待确认，6:已退租，7:续约待确认）")
    private LeaseTerm status;

    @Schema(description = "租约来源（1:新签，2:续约）")
    private Integer sourceType;

    @Schema(description = "备注信息")
    private String additionalInfo;
}
