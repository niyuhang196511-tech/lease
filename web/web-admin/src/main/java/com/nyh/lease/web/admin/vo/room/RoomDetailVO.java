package com.nyh.lease.web.admin.vo.room;

import com.nyh.lease.model.entity.*;
import com.nyh.lease.web.admin.vo.attr.AttrValueVO;
import com.nyh.lease.web.admin.vo.graph.GraphVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Schema(description = "房间详情信息 VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoomDetailVO extends RoomInfo {
    @Schema(description = "所属公寓信息")
    private ApartmentInfo apartmentInfo;

    @Schema(description = "图片列表")
    private List<GraphVO> graphVOList;

    @Schema(description = "属性信息列表")
    private List<AttrValueVO> attrValueVOList;

    @Schema(description = "配套信息列表")
    private List<FacilityInfo> facilityInfoList;

    @Schema(description = "标签信息列表")
    private List<LabelInfo> labelInfoList;

    @Schema(description = "支付方式列表")
    private List<PaymentType> paymentTypeList;

    @Schema(description = "可选租期列表")
    private List<LeaseTerm> leaseTermList;
}
