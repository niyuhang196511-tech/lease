package com.nyh.lease.web.admin.vo.system.user;

import com.baomidou.mybatisplus.annotation.TableField;
import com.nyh.lease.model.entity.SystemUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Schema(description = "系统用户项VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class SystemUserItemVO extends SystemUser {
    @Schema(description = "岗位名称")
    @TableField(value = "post_name")
    private String postName;
}
