package com.nyh.lease.web.admin.controller.apartment;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.service.LabelInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 标签管理
 */
@Tag(name = "标签管理", description = "标签管理")
@RestController
@RequestMapping("/admin/label")
public class LabelInfoController {

    @Autowired
    private LabelInfoService labelInfoService;

    /**
     * SpringMVC框架，可以将请求参数type = 1这个值转换为ItemType枚举类型吗？
     * WebDataBinder 提供了数据转换的绑定接口，但是存在问题，它将参数值与枚举名称进行的转换，不是与枚举的属性值进行转换
     * 解决方案：需要自定义转换器，将参数值转换到枚举类型值上，而不是名称上。
     *
     * 自定义StringToItemTypeConverter转换器不通用，因为由好多枚举类，需要定义很多个这种类型的转换，属于重复代码
     * 解决问题：我们需要定义一个通用的类型转换器，可以将参数类型转换各个枚举类型，需要定义一个这样的类型转换器即可。
     */
    @Operation(description = "获取标签列表")
    @GetMapping("/list")
    public Result<List<LabelInfo>> list(@Parameter(description = "标签类型") @RequestParam(required = false) ItemType type) {
        LambdaQueryWrapper<LabelInfo> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(type != null, LabelInfo::getType, type);

        List<LabelInfo> list = labelInfoService.list(wrapper);
        return Result.ok(list);
    }

    @Operation(description = "保存或者更新标签")
    @PostMapping("/saveOrUpdate")
    public Result<LabelInfo> saveOrUpdate(@RequestBody LabelInfo labelInfo) {
        labelInfoService.saveOrUpdate(labelInfo);
        return Result.ok();
    }

    @Operation(description = "删除标签")
    @DeleteMapping("/deleteById")
    public Result<LabelInfo> deleteById(@Parameter(description = "标签ID") @RequestParam Long id) {
        labelInfoService.removeById(id);
        return Result.ok();
    }
}
