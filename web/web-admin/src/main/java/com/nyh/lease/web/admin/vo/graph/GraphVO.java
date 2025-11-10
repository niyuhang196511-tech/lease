package com.nyh.lease.web.admin.vo.graph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 */
@Schema(description = "图片信息 VO")
@Data
public class GraphVO {
    @Schema(description = "图片名称")
    private String name;

    @Schema(description = "图片地址")
    private String url;
}
