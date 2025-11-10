package com.nyh.lease.web.admin.dto.agreement;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
@Schema(description = "租约查询信息 DTO")
@Data
public class AgreementQueryDTO {
    @Schema(description = "公寓所处省份id")
    private Long provinceId;

    @Schema(description = "公寓所处城市id")
    private Long cityId;

    @Schema(description = "公寓所处区域id")
    private Long districtId;

    @Schema(description = "公寓id")
    private Long apartmentId;

    @Schema(description = "房间号")
    private String roomNumber;

    @Schema(description = "用户姓名")
    private String name;

    @Schema(description = "用户手机号码")
    private String phone;
}
