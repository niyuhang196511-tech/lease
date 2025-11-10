package com.nyh.lease.web.admin.dto.room;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Schema(description = "房间查询信息 DTO")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomQueryDTO {

    @Schema(description = "省份Id")
    private Long provinceId;

    @Schema(description = "城市Id")
    private Long cityId;

    @Schema(description = "区域Id")
    private Long districtId;

    @Schema(description = "公寓Id")
    private Long apartmentId;
}
