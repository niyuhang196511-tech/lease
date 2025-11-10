package com.nyh.lease.web.admin.vo.attr;

import com.nyh.lease.model.entity.AttrKey;
import com.nyh.lease.model.entity.AttrValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Schema(description = "房间属性视图对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AttrKeyVO extends AttrKey {

    @Schema(description = "属性值集合")
    private List<AttrValue> attrValueList;
}
