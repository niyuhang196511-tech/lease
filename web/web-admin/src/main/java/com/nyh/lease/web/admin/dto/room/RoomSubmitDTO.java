package com.nyh.lease.web.admin.dto.room;

import com.nyh.lease.model.entity.RoomInfo;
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
@Schema(description = "房间提交信息 DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoomSubmitDTO extends RoomInfo {
    @Schema(description = "图片列表")
    private List<GraphVO> graphVOList;

    @Schema(description = "属性信息列表")
    private List<Long> attrValueIds;

    @Schema(description = "配套信息列表")
    private List<Long> facilityInfoIds;

    @Schema(description = "标签信息列表")
    private List<Long> labelInfoIds;

    @Schema(description = "支付方式列表")
    private List<Long> paymentIds;

    @Schema(description = "可选租期列表")
    private List<Long> leaseTermIds;

}
