package com.nyh.lease.web.admin.vo.apartment;

import com.nyh.lease.model.entity.ApartmentInfo;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.entity.FeeValue;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.web.admin.vo.fee.FeeValueVO;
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
@Schema(description = "公寓详情实体")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApartmentDetailVO extends ApartmentInfo {

    @Schema(description = "图片列表")
    private List<GraphVO> graphVOList;

    @Schema(description = "标签列表")
    private List<LabelInfo> labelInfoList;

    @Schema(description = "配套列表")
    private List<FacilityInfo> facilityInfoList;

    @Schema(description = "杂费列表")
    private List<FeeValueVO> feeValueVOList;
}
