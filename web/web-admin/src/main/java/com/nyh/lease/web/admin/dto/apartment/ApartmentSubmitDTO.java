package com.nyh.lease.web.admin.dto.apartment;

import com.nyh.lease.model.entity.ApartmentInfo;
import com.nyh.lease.web.admin.vo.graph.GraphVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 */
@Schema(description = "公寓保存信息VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApartmentSubmitDTO extends ApartmentInfo {
    @Schema(description = "公寓配套id")
    private List<Long> facilityInfoIds;

    @Schema(description = "公寓标签id")
    private List<Long> labelIds;

    @Schema(description = "公寓杂费value_id")
    private List<Long> feeValueIds;

    @Schema(description = "公寓图片信息")
    private List<GraphVO> graphVoList;
}
