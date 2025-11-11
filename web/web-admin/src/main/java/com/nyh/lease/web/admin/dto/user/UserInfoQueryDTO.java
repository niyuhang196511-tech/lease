package com.nyh.lease.web.admin.dto.user;

import com.nyh.lease.model.enums.BaseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Schema(description = "用户信息查询DTO")
@Data
public class UserInfoQueryDTO {
    @Schema(description = "用户收集号码")
    private String phone;

    @Schema(description = "用户状态")
    private BaseStatus status;
}
