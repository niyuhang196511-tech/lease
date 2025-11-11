package com.nyh.lease.web.admin.controller.system;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.SystemPost;
import com.nyh.lease.model.enums.BaseStatus;
import com.nyh.lease.web.admin.service.SystemPostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Tag(name = "岗位信息管理", description = "岗位信息管理相关接口")
@RestController
@RequestMapping("/admin/system/post")
public class SystemPostController {

    @Autowired
    private SystemPostService systemPostService;

    @Operation(summary = "分页获取岗位信息")
    @GetMapping("/page")
    public Result<IPage<SystemPost>> page(@RequestParam Long current, @RequestParam Long limit) {
        IPage<SystemPost> page = new Page<>(current, limit);
        systemPostService.page(page);
        return Result.ok(page);
    }

    @Operation(summary = "保存或更新岗位信息")
    @PostMapping("/saveOrUpdate")
    public Result<SystemPost> saveOrUpdate(@RequestBody SystemPost systemPost) {
        systemPostService.saveOrUpdate(systemPost);
        return Result.ok();
    }

    @Operation(summary = "根据id删除岗位")
    @DeleteMapping("/deleteById")
    public Result<SystemPost> deleteById(@RequestParam Long id) {
        systemPostService.removeById(id);
        return Result.ok();
    }

    @Operation(summary = "获取全部岗位列表")
    @GetMapping("list")
    public Result<List<SystemPost>> list() {
        return Result.ok(systemPostService.list());
    }

    @Operation(summary = "根据id获取岗位信息")
    @GetMapping("/getById")
    public Result<SystemPost> getById(@RequestParam Long id) {
        return Result.ok(systemPostService.getById(id));
    }

    @Operation(summary = "根据岗位id修改状态")
    @PostMapping("/updateStatusByPostId")
    public Result<SystemPost> updateStatusByPostId(@RequestParam Long id, @RequestParam BaseStatus status) {
        systemPostService.update(new LambdaUpdateWrapper<SystemPost>().eq(SystemPost::getId, id)
                .set(SystemPost::getStatus, status));
        return Result.ok();
    }
}
