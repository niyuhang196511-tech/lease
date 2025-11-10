package com.nyh.lease.web.admin.vo.apartment;

import com.nyh.lease.model.entity.ApartmentInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 */
@Schema(description = "公寓列表实体")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApartmentItemVO extends ApartmentInfo {
    @Schema(description = "房间总数")
    private Long totalRomCount;

    @Schema(description = "空闲房间数据")
    private Long feeRoomCount;
}
