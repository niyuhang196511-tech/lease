package com.nyh.lease.web.admin.vo.attr;

import com.nyh.lease.model.entity.AttrValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author 28304
 * @date 2025/11/8
 * @description
 */
@Schema(description = "属性值信息 VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AttrValueVO extends AttrValue {
    @Schema(description = "对应属性KeyName")
    private String attrKeyName;
}
