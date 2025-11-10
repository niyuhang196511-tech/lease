package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 城市
 *
 * CREATE TABLE `city_info` (
 *   `id` int NOT NULL AUTO_INCREMENT COMMENT '城市id',
 *   `name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '城市名称',
 *   `province_id` int DEFAULT NULL COMMENT '所属省份id',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=6591 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;
 */
@Schema(description = "城市信息")
@TableName("city_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CityInfo extends BaseEntity {
    @Schema(description = "城市名称")
    @TableField("name")
    private String name;

    @Schema(description = "所属省份id")
    @TableField("province_id")
    private Long provinceId;
}
