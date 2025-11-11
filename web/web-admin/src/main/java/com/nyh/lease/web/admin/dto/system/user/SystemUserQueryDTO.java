package com.nyh.lease.web.admin.dto.system.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Schema(description = "系统用户查询DTO")
@Data
public class SystemUserQueryDTO {
    @Schema(description= "员工姓名")
    private String name;

    @Schema(description= "手机号码")
    private String phone;
}
