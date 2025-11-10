package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.nyh.lease.model.enums.ReleaseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓信息表
 * <p>
 * CREATE TABLE `apartment_info` (
 * `id` bigint NOT NULL AUTO_INCREMENT COMMENT '公寓id',
 * `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '公寓名称',
 * `introduction` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '公寓介绍',
 * `district_id` bigint DEFAULT NULL COMMENT '所处区域id',
 * `district_name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '区域名称',
 * `city_id` bigint DEFAULT NULL COMMENT '所处城市id',
 * `city_name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '城市名称',
 * `province_id` bigint DEFAULT NULL COMMENT '所处省份id',
 * `province_name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '省份名称',
 * `address_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '详细地址',
 * `latitude` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '经度',
 * `longitude` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '纬度',
 * `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '公寓前台电话',
 * `is_release` tinyint DEFAULT NULL COMMENT '是否发布（1:发布，0:未发布）',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='公寓信息表';
 */
@Schema(description = "公寓信息表")
@TableName("apartment_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApartmentInfo extends BaseEntity {

    @Schema(description = "公寓名称")
    @TableField("name")
    private String name;

    @Schema(description = "公寓介绍")
    @TableField("introduction")
    private String introduction;

    @Schema(description = "所处区域id")
    @TableField("district_id")
    private Long districtId;

    @Schema(description = "区域名称")
    @TableField("district_name")
    private String districtName;

    @Schema(description = "所处城市id")
    @TableField("city_id")
    private Long cityId;

    @Schema(description = "城市名称")
    @TableField("city_name")
    private String cityName;

    @Schema(description = "所处省份id")
    @TableField("province_id")
    private Long provinceId;

    @Schema(description = "省份名称")
    @TableField("province_name")
    private String provinceName;

    @Schema(description = "详细地址")
    @TableField("address_detail")
    private String addressDetail;

    @Schema(description = "经度")
    @TableField("latitude")
    private String latitude;

    @Schema(description = "纬度")
    @TableField("longitude")
    private String longitude;

    @Schema(description = "公寓前台电话")
    @TableField("phone")
    private String phone;

    @Schema(description = "是否发布（1:发布，0:未发布）")
    @TableField("is_release")
    private ReleaseStatus isRelease;
}
