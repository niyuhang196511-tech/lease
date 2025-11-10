package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.nyh.lease.model.enums.ItemType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/5
 * @description
 *
 * CREATE TABLE `graph_info` (
 *   `id` bigint NOT NULL AUTO_INCREMENT COMMENT '图片id',
 *   `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '图片名称',
 *   `item_type` tinyint DEFAULT NULL COMMENT '图片所属对象类型（1:apartment,2:room）',
 *   `item_id` bigint DEFAULT NULL COMMENT '图片所有对象id',
 *   `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '图片地址',
 *   `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 *   `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 *   `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 *   PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=172 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='图片信息表';
 */
@Schema(description = "图片管理")
@TableName
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GraphInfo extends BaseEntity{
    @Schema(description = "图片名称")
    @TableField("name")
    private String name;

    @Schema(description = "图片所属对象类型（1:apartment,2:room）")
    @TableField("item_type")
    private ItemType itemType;

    @Schema(description = "图片所有对象id")
    @TableField("item_id")
    private Long itemId;

    @Schema(description = "图片地址")
    @TableField("url")
    private String url;
}
