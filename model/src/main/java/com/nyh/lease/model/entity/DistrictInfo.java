package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 区域信息
 *
 * CREATE TABLE `district_info` (
 *   `id` int NOT NULL AUTO_INCREMENT COMMENT '区域id',
 *   `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '区域名称',
 *   `city_id` int DEFAULT NULL COMMENT '所属城市id',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=659012 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;
 */
@Schema(description = "区域信息")
@TableName("district_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper=true)
public class DistrictInfo extends BaseEntity {
    @Schema(description = "区域名称")
    @TableField("name")
    private String name;

    @Schema(description = "所属城市id")
    @TableField("city_id")
    private Long cityId;
}
