package com.nyh.lease.web.admin.vo.fee;

import com.nyh.lease.model.entity.FeeKey;
import com.nyh.lease.model.entity.FeeValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Schema(description = "杂费属性和值列表")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FeeKeyVO extends FeeKey {

    @Schema(description = "值列表")
    private List<FeeValue> feeValueList;
}
