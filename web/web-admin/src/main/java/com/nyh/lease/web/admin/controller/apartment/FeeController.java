package com.nyh.lease.web.admin.controller.apartment;

import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.FeeKey;
import com.nyh.lease.model.entity.FeeValue;
import com.nyh.lease.web.admin.service.FeeKeyService;
import com.nyh.lease.web.admin.service.FeeValueService;
import com.nyh.lease.web.admin.vo.fee.FeeKeyVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Tag(name = "杂费管理", description = "杂费管理API")
@RestController
@RequestMapping("/admin/fee")
public class FeeController {

    @Autowired
    private FeeKeyService feeKeyService;

    @Autowired
    private FeeValueService feeValueService;

    @Operation(summary = "查询全部杂费名称和杂费值列表", description = "查询全部杂费名称和杂费值列表API")
    @GetMapping("/list")
    public Result<List<FeeKeyVO>> list() {
        List<FeeKeyVO> feeKeyVOList = feeKeyService.feeList();
        return Result.ok(feeKeyVOList);
    }

    @Operation(summary = "保存或更新杂费名称", description = "保存或更新杂费名称API")
    @PostMapping("/key/saveOrUpdate")
    public Result<FeeKey> saveOrUpdateFeeKey(@RequestBody FeeKey feeKey) {
        feeKeyService.saveOrUpdate(feeKey);
        return Result.ok();
    }

    @Operation(summary = "保存或更新杂费值", description = "保存或更新杂费值API")
    @PostMapping("/value/saveOrUpdate")
    public Result<FeeValue> saveOrUpdateFeeValue(@RequestBody FeeValue feeValue) {
        feeValueService.saveOrUpdate(feeValue);
        return Result.ok();
    }

    @Operation(summary = "根据ID删除杂费名称", description = "根据ID删除杂费名称API")
    @DeleteMapping("/key/deleteById")
    public Result<FeeKey> deleteFeeKeyById(@Parameter(description = "名称ID") @RequestParam("id") Long id) {
        feeKeyService.removeById(id);
        return Result.ok();
    }

    @Operation(summary = "根据ID删除杂费值", description = "根据ID删除杂费值API")
    @DeleteMapping("/value/deleteById")
    public Result<FeeValue> deleteFeeValueById(@Parameter(description = "值ID") @RequestParam("id") Long id) {
        feeValueService.removeById(id);
        return Result.ok();
    }
}
