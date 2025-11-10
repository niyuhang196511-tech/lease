package com.nyh.lease.web.admin.dto.apartment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 */
@Schema(description = "公寓查询信息DTO")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApartmentQueryDTO {
    @Schema(description = "省份ID")
    private String provinceId;

    @Schema(description = "城市ID")
    private String cityId;

    @Schema(description = "区县ID")
    private String districtId;
}
