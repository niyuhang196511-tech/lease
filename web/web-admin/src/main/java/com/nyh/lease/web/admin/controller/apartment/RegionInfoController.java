package com.nyh.lease.web.admin.controller.apartment;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.CityInfo;
import com.nyh.lease.model.entity.DistrictInfo;
import com.nyh.lease.model.entity.ProvinceInfo;
import com.nyh.lease.web.admin.service.CityInfoService;
import com.nyh.lease.web.admin.service.DistrictInfoService;
import com.nyh.lease.web.admin.service.ProvinceInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 区域信息Controller
 */
@Tag(name = "区域信息管理", description = "区域信息相关接口")
@RestController
@RequestMapping("/admin/region")
public class RegionInfoController {

    @Autowired
    private ProvinceInfoService provinceInfoService;

    @Autowired
    private CityInfoService cityInfoService;

    @Autowired
    private DistrictInfoService districtInfoService;

    @Operation(summary = "获取所有省份信息", description = "获取所有省份信息API")
    @GetMapping("/province/list")
    public Result<List<ProvinceInfo>> listProvince() {
        List<ProvinceInfo> list = provinceInfoService.list();
        return Result.ok(list);
    }

    @Operation(summary = "获取所有城市信息", description = "获取所有城市信息API")
    @GetMapping("/city/listByProvinceId")
    public Result<List<CityInfo>> listCityByProvinceId(@Parameter(description = "省份ID") @RequestParam("provinceId") Long provinceId) {
        LambdaQueryWrapper<CityInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CityInfo::getProvinceId, provinceId);
        List<CityInfo> list = cityInfoService.list(wrapper);
        return Result.ok(list);
    }

    @Operation(summary = "获取所有区县信息", description = "获取所有区县信息API")
    @GetMapping("/district/listByCityId")
    public Result<List<DistrictInfo>> listDistrictByCityId(@Parameter(description = "城市ID") @RequestParam("cityId") Long cityId) {
        LambdaQueryWrapper<DistrictInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DistrictInfo::getCityId, cityId);
        List<DistrictInfo> list = districtInfoService.list(wrapper);
        return Result.ok(list);
    }
}
