package com.nyh.lease.web.admin.controller.apartment;

import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.LeaseTerm;
import com.nyh.lease.web.admin.service.LeaseTermService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/2
 * @description 租期管理
 */
@Tag(name = "租期管理", description = "租期管理相关接口")
@RestController
@RequestMapping("/admin/term")
public class LeaseTermController {

    @Autowired
    private LeaseTermService leaseTermService;

    @Operation(description = "获取租期列表")
    @GetMapping("/list")
    public Result<List<LeaseTerm>> list() {
        List<LeaseTerm> leaseTermList = leaseTermService.list();
        return Result.ok(leaseTermList);
    }

    @Operation(description = "根据ID删除租期")
    @DeleteMapping("/deleteById")
    public Result<LeaseTerm> deleteById(@Parameter(description = "租期ID") @RequestParam Long id) {
        leaseTermService.removeById(id);
        return Result.ok();
    }

    @Operation(description = "保存或更新租期")
    @PostMapping("/saveOrUpdate")
    public Result<LeaseTerm> saveOrUpdate(@RequestBody LeaseTerm leaseTerm) {
        leaseTermService.saveOrUpdate(leaseTerm);
        return Result.ok();
    }
}
