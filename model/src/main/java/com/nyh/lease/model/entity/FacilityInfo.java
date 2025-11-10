package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.nyh.lease.model.enums.ItemType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 配套信息
 * <p>
 * CREATE TABLE `facility_info` (
 * `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增逐渐',
 * `type` tinyint DEFAULT NULL COMMENT '类型（1:公寓图片,2:房间图片）',
 * `name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '名称',
 * `icon` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=58 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='配套信息表';
 */
@Schema(description = "配套信息")
@TableName("facility_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FacilityInfo extends BaseEntity {
    @Schema(description = "类型（1:公寓图片,2:房间图片）")
    @TableField("type")
    private ItemType type;

    @Schema(description = "名称")
    @TableField("name")
    private String name;

    @Schema(description = "图标")
    @TableField("icon")
    private String icon;
}
