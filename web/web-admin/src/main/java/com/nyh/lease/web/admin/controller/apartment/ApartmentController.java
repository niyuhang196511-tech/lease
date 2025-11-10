package com.nyh.lease.web.admin.controller.apartment;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.ApartmentInfo;
import com.nyh.lease.model.enums.ReleaseStatus;
import com.nyh.lease.web.admin.dto.apartment.ApartmentQueryDTO;
import com.nyh.lease.web.admin.service.ApartmentInfoService;
import com.nyh.lease.web.admin.dto.apartment.ApartmentSubmitDTO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentDetailVO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 */
@Tag(name = "公寓信息", description = "公寓信息相关接口")
@RestController
@RequestMapping("/admin/apartment")
public class ApartmentController {

    @Autowired
    private ApartmentInfoService apartmentInfoService;

    @Operation(summary = "保存或更新公寓信息", description = "保存或更新公寓信息")
    @PostMapping("/saveOrUpdate")
    public Result<ApartmentInfo> saveOrUpdate(@RequestBody ApartmentSubmitDTO apartmentSubmitDTO) {
        apartmentInfoService.saveOrUpdateApartmentInfo(apartmentSubmitDTO);
        return Result.ok();
    }

    @Operation(summary = "查询公寓列表", description = "查询公寓列表")
    @GetMapping("/pageItem")
    public Result<IPage<ApartmentItemVO>> pageItem(@RequestParam Long current, @RequestParam Long size,
                                                   @ParameterObject ApartmentQueryDTO apartmentQueryDTO) {
        IPage<ApartmentItemVO> page = new Page<>(current, size);
        apartmentInfoService.pageApartmentItemByQuery(page, apartmentQueryDTO);
        return Result.ok(page);
    }

    @Operation(summary = "获取公寓详情", description = "获取公寓详情")
    @GetMapping("/getDetailById")
    public Result<ApartmentDetailVO> getDetailById(@RequestParam Long id) {
        ApartmentDetailVO apartmentDetailVO = apartmentInfoService.getApartmentDetailById(id);
        return Result.ok(apartmentDetailVO);
    }

    @Operation(summary = "删除公寓信息", description = "删除公寓信息")
    @DeleteMapping("/removeById")
    public Result<ApartmentInfo> removeById(@RequestParam Long id) {
        apartmentInfoService.removeApartmentById(id);
        return Result.ok();
    }

    @Operation(summary = "根据id修改公寓发布状态", description = "根据id修改公寓发布状态")
    @PostMapping("/updateReleaseStatusById")
    public Result<ApartmentInfo> updateReleaseStatusById(@RequestParam Long id, @RequestParam ReleaseStatus status) {
        apartmentInfoService.update(new LambdaUpdateWrapper<ApartmentInfo>().eq(ApartmentInfo::getId, id)
                .set(ApartmentInfo::getIsRelease, status));
        return Result.ok();
    }

    @Operation(summary = "根据区县id查询公寓信息列表", description = "根据区县id查询公寓信息列表")
    @GetMapping("/listInfoByDistrictId")
    public Result<List<ApartmentInfo>> listInfoByDistrictId(@RequestParam Long id) {
        List<ApartmentInfo> apartmentInfoList =
                apartmentInfoService.list(new LambdaQueryWrapper<ApartmentInfo>().eq(ApartmentInfo::getDistrictId, id));
        return Result.ok(apartmentInfoList);
    }

}
