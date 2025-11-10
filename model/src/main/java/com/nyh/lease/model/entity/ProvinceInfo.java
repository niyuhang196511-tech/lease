package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/4
 * @description 省份信息
 * <p>
 * CREATE TABLE `province_info` (
 * `id` bigint NOT NULL AUTO_INCREMENT COMMENT '省份id',
 * `name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '省份名称',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=66 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;
 */
@Schema(name = "省份信息", description = "省份信息")
@TableName("province_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ProvinceInfo extends BaseEntity {
    @Schema(name = "省名称", description = "省名称")
    @TableField("name")
    private String name;
}
