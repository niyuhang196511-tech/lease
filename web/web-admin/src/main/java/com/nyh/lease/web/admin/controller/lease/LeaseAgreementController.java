package com.nyh.lease.web.admin.controller.lease;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.LeaseAgreement;
import com.nyh.lease.model.enums.LeaseStaus;
import com.nyh.lease.web.admin.dto.agreement.AgreementQueryDTO;
import com.nyh.lease.web.admin.service.LeaseAgreementService;
import com.nyh.lease.web.admin.vo.agreement.AgreementVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
@Tag(name = "租约管理", description = "租约管理")
@RestController
@RequestMapping("/admin/agreement")
public class LeaseAgreementController {
    @Autowired
    private LeaseAgreementService leaseAgreementService;

    @Operation(summary = "保存或者修改租约信息")
    @PostMapping("/saveOrUpdate")
    public Result<LeaseAgreement> saveOrUpdate(@RequestBody LeaseAgreement leaseAgreement) {
        leaseAgreementService.saveOrUpdate(leaseAgreement);
        return Result.ok();
    }

    @Operation(summary = "根据条件分页查询租约列表", description = "根据条件分页查询租约列表")
    @GetMapping("/page")
    public Result<IPage<AgreementVO>> page(@RequestParam Long current, @RequestParam Long size, @ParameterObject AgreementQueryDTO agreementQueryDTO) {
        IPage<AgreementVO> page = new Page<>(current, size);
        leaseAgreementService.pageAgreementByQuery(page, agreementQueryDTO);
        return Result.ok(page);
    }

    @Operation(summary = "根据id查询租约信息", description = "根据id查询租约信息")
    @GetMapping("/getById")
    public Result<AgreementVO> getById(@RequestParam Long id) {
        AgreementVO agreementVO = leaseAgreementService.getAgreementById(id);
        return Result.ok(agreementVO);
    }

    @Operation(summary = "根据id删除租约信息", description = "根据id删除租约信息")
    @DeleteMapping("/removeById")
    public Result<LeaseAgreement> removeById(@RequestParam Long id) {
        leaseAgreementService.removeById(id);
        return Result.ok();
    }

    @Operation(summary = "根据id更新租约状态", description = "根据id更新租约状态")
    @PostMapping("/updateStatusById")
    public Result<LeaseAgreement> updateStatusById(@RequestParam Long id, @RequestParam LeaseStaus status) {
        leaseAgreementService.update(new LambdaUpdateWrapper<LeaseAgreement>().eq(LeaseAgreement::getId, id).eq(LeaseAgreement::getStatus, status));
        return Result.ok();
    }
}
