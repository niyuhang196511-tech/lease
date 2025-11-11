package com.nyh.lease.web.admin.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.UserInfo;
import com.nyh.lease.model.enums.BaseStatus;
import com.nyh.lease.web.admin.dto.user.UserInfoQueryDTO;
import com.nyh.lease.web.admin.service.UserInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Tag(name = "平台用户管理", description = "平台用户管理相关接口")
@RestController
@RequestMapping("/admin/user")
public class UserInfoController {
    @Autowired
    private UserInfoService userInfoService;


    @Operation(summary = "分页查询用户信息")
    @GetMapping("/page")
    public Result<IPage<UserInfo>> pageUserInfo(@RequestParam Long current, @RequestParam Long size,
                                                @ParameterObject UserInfoQueryDTO userInfoQueryDTO) {
        IPage<UserInfo> page = new Page<>(current, size);
        userInfoService.page(page,
                new LambdaQueryWrapper<UserInfo>().like(userInfoQueryDTO.getPhone() != null, UserInfo::getPhone,
                                userInfoQueryDTO.getPhone())
                        .eq(userInfoQueryDTO.getStatus() != null, UserInfo::getStatus, userInfoQueryDTO.getStatus()));
        return Result.ok(page);
    }

    @Operation(summary = "根据用户id更新账号状态")
    @GetMapping("/updateStatusById")
    public Result<UserInfo> updateStatusById(@RequestParam Long id, @RequestParam BaseStatus status) {
        userInfoService.update(new LambdaUpdateWrapper<UserInfo>().eq(UserInfo::getId, id)
                .set(UserInfo::getStatus, status));
        return Result.ok();
    }
}
