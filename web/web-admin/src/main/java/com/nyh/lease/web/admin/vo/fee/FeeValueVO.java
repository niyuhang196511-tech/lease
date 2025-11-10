package com.nyh.lease.web.admin.vo.fee;

import com.nyh.lease.model.entity.FeeValue;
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
@Schema(description = "杂费值")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FeeValueVO extends FeeValue {
    @Schema(description = "费用所对的fee_key名称")
    private String feeKeyName;
}
