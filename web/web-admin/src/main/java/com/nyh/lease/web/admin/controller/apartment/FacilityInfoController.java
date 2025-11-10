package com.nyh.lease.web.admin.controller.apartment;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.service.FacilityInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/3
 * @description
 */
@Tag(name = "配套信息", description = "配套信息相关接口")
@RestController
@RequestMapping("/admin/facility")
public class FacilityInfoController {

    @Autowired
    private FacilityInfoService facilityInfoService;

    @Operation(summary = "获取配套信息列表", description = "获取配套信息列表接口")
    @GetMapping("/list")
    public Result<List<FacilityInfo>> list(@Parameter(description = "类型（1:公寓,2:房间）", required = false) @RequestParam(value = "type", required = false) ItemType type) {
        LambdaQueryWrapper<FacilityInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(type != null, FacilityInfo::getType, type);
        List<FacilityInfo> list = facilityInfoService.list(wrapper);
        return Result.ok(list);
    }

    @Operation(summary = "保存或修改配套信息", description = "保存或修改配套信息接口")
    @PostMapping("/saveOrUpdate")
    public Result<FacilityInfo> saveOrUpdate(@RequestBody FacilityInfo facilityInfo) {
        facilityInfoService.saveOrUpdate(facilityInfo);
        return Result.ok();
    }

    @Operation(summary = "删除配套信息", description = "删除配套信息接口")
    @DeleteMapping("/deleteById")
    public Result<FacilityInfo> deleteById(@Parameter(description = "配套信息ID", required = true) @RequestParam("id") Long id) {
        facilityInfoService.removeById(id);
        return Result.ok();
    }

}
