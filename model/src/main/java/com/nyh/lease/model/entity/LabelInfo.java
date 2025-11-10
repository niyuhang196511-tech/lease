package com.nyh.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.nyh.lease.model.enums.ItemType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serial;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 标签管理
 * <p>
 * CREATE TABLE `label_info` (
 * `id` bigint NOT NULL AUTO_INCREMENT,
 * `type` tinyint DEFAULT NULL COMMENT '类型（1:公寓标签,2:房间标签）',
 * `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '标签名称',
 * `create_time` timestamp NULL DEFAULT NULL COMMENT '创建时间',
 * `update_time` timestamp NULL DEFAULT NULL COMMENT '更新时间',
 * `is_deleted` tinyint DEFAULT '0' COMMENT '是否删除',
 * PRIMARY KEY (`id`) USING BTREE
 * ) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='标签信息表';
 */
@Schema(name = "配套标签管理", description = "房间/公寓配套标签管理")
@TableName("label_info")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LabelInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "类型（1:公寓标签,2:房间标签）")
    @TableField("type")
    private ItemType type;

    @Schema(description = "标签名称")
    @TableField("name")
    private String name;
}
