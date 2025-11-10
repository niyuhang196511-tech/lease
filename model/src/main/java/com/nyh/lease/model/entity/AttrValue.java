package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/4
 * @description 房间基本属性值
 * <p>
 * CREATE TABLE `attr_value` (
 * `id` bigint NOT NULL AUTO_INCREMENT,
 * `name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '属性value',
 * `attr_key_id` bigint DEFAULT NULL COMMENT '对应的属性key_id',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '修改时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC
 * COMMENT='房间基本属性值表';
 */
@Schema(description = "房间基本属性值")
@TableName("attr_value")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AttrValue extends BaseEntity {
    @Schema(description = "属性value")
    @TableField("name")
    private String name;

    @Schema(description = "对应的属性key_id")
    @TableField("attr_key_id")
    private Long attrKeyId;
}
