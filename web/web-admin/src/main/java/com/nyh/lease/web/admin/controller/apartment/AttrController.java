package com.nyh.lease.web.admin.controller.apartment;

import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.AttrKey;
import com.nyh.lease.model.entity.AttrValue;
import com.nyh.lease.web.admin.service.AttrKeyService;
import com.nyh.lease.web.admin.service.AttrValueService;
import com.nyh.lease.web.admin.vo.attr.AttrKeyVO;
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
@Tag(name = "房间基本属性", description = "房间基本属性API")
@RestController
@RequestMapping("/admin/attr")
public class AttrController {

    @Autowired
    private AttrKeyService attrKeyService;

    @Autowired
    private AttrValueService attrValueService;

    @Operation(summary = "查询全部属性名和属性值列表", description = "查询全部属性名和属性值列表API")
    @GetMapping("/list")
    public Result<List<AttrKeyVO>> list() {
        List<AttrKeyVO> attrKeyVOList = attrKeyService.attrList();
        attrKeyVOList.forEach(attrKeyVO -> attrKeyVO.getAttrValueList()
                .forEach(System.out::println));
        return Result.ok(attrKeyVOList);
    }

    @Operation(summary = "保存或更新属性", description = "保存或更新属性API")
    @PostMapping("/key/saveOrUpdate")
    public Result<AttrKey> saveOrUpdateAttrKey(@RequestBody AttrKey attrKey) {
        attrKeyService.saveOrUpdate(attrKey);
        return Result.ok();
    }


    @Operation(summary = "保存或更新属性值", description = "保存或更新属性值API")
    @PostMapping("/value/saveOrUpdate")
    public Result<AttrValue> saveOrUpdateAttrValue(@RequestBody AttrValue attrValue) {
        attrValueService.saveOrUpdate(attrValue);
        return Result.ok();
    }

    @Operation(summary = "根据ID删除属性", description = "根据ID删除属性API")
    @DeleteMapping("/key/deleteById")
    public Result<AttrKey> deleteByIdAttrKey(@Parameter(description = "属性ID") @RequestParam("id") Long id) {
        attrKeyService.removeById(id);
        return Result.ok();
    }

    @Operation(summary = "根据ID删除属性值", description = "根据ID删除属性值API")
    @DeleteMapping("/value/deleteById")
    public Result<AttrValue> deleteByIdAttrValue(@Parameter(description = "属性值ID") @RequestParam("id") Long id) {
        attrValueService.removeById(id);
        return Result.ok();
    }
}
