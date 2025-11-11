package com.nyh.lease.web.admin.controller.system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.SystemUser;
import com.nyh.lease.model.enums.BaseStatus;
import com.nyh.lease.web.admin.dto.system.user.SystemUserQueryDTO;
import com.nyh.lease.web.admin.service.SystemPostService;
import com.nyh.lease.web.admin.service.SystemUserService;
import com.nyh.lease.web.admin.vo.system.user.SystemUserItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.codec.digest.DigestUtils;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Tag(name = "系统用户管理", description = "系统用户管理相关接口")
@RestController
@RequestMapping("/admin/system/user")
public class SystemUserController {
    @Autowired
    private SystemUserService systemUserService;
    @Autowired
    private SystemPostService systemPostService;


    @Operation(summary = "根据条件分页查询后台用户列表")
    @GetMapping("/page")
    public Result<IPage<SystemUserItemVO>> page(@RequestParam Long current, @RequestParam Long size,
                                                @ParameterObject SystemUserQueryDTO systemUserQueryDTO) {
        IPage<SystemUserItemVO> page = new Page<>(current, size);
        systemUserService.pageSystemUserByQuery(page, systemUserQueryDTO);
        return Result.ok(page);
    }

    @Operation(summary = "根据ID查询后台用户信息")
    @GetMapping("/getById")
    public Result<SystemUserItemVO> getById(@RequestParam Long id) {
        SystemUserItemVO systemUserItemVO = systemUserService.getSystemUserById(id);
        return Result.ok(systemUserItemVO);
    }

    @Operation(summary = "保存或更新后台用户信息")
    @PostMapping("/saveOrUpdate")
    public Result<SystemUser> saveOrUpdate(@RequestBody SystemUser systemUser) {

        if (systemUser.getPassword() != null) {
            // 密码加密
            systemUser.setPassword(DigestUtils.md5Hex(systemUser.getPassword()));
        }

        systemUserService.saveOrUpdate(systemUser);

        return Result.ok();
    }

    @Operation(summary = "判断后台用户名是否可用")
    @GetMapping("/isUserNameAvailable")
    public Result<Boolean> isUserNameAvailable(@RequestParam String username) {
        long count =
                systemUserService.count(new LambdaQueryWrapper<SystemUser>().eq(SystemUser::getUsername, username));
        return Result.ok(count == 0);
    }

    @Operation(summary = "根据ID删除后台用户信息")
    @DeleteMapping("/deleteById")
    public Result<SystemUser> deleteById(@RequestParam Long id) {
        systemUserService.removeById(id);
        return Result.ok();
    }

    @Operation(summary = "根据ID修改后台用户状态")
    @PostMapping("/updateStatusByUserId")
    public Result<SystemUser> updateStatusByUserId(@RequestParam Long id, @RequestParam BaseStatus status) {
        systemUserService.update(new LambdaUpdateWrapper<SystemUser>().eq(SystemUser::getId, id)
                .set(SystemUser::getStatus, status));
        return Result.ok();
    }
}
