package com.nyh.lease.web.admin.controller.apartment;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.RoomInfo;
import com.nyh.lease.model.enums.ReleaseStatus;
import com.nyh.lease.web.admin.dto.room.RoomQueryDTO;
import com.nyh.lease.web.admin.dto.room.RoomSubmitDTO;
import com.nyh.lease.web.admin.service.RoomInfoService;
import com.nyh.lease.web.admin.vo.room.RoomDetailVO;
import com.nyh.lease.web.admin.vo.room.RoomItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Tag(name = "房间信息", description = "房间信息相关接口")
@RestController
@RequestMapping("/admin/room")
public class RoomController {
    @Autowired
    private RoomInfoService roomInfoService;

    @Operation(summary = "保存或更新房间信息", description = "保存或更新房间信息")
    @PostMapping("/saveOrUpdate")
    public Result<RoomInfo> saveOrUpdate(@RequestBody RoomSubmitDTO roomSubmitDTO) {
        roomInfoService.saveOrUpdateRoom(roomSubmitDTO);
        return Result.ok();
    }

    @Operation(summary = "分页查询房间信息", description = "根据查询条件分页查询房间信息")
    @GetMapping("/pageItem")
    public Result<IPage<RoomItemVO>> pageItem(@RequestParam Long current, @RequestParam Long size,
                                              @ParameterObject RoomQueryDTO roomQueryDTO) {
        IPage<RoomItemVO> page = new Page<>(current, size);
        roomInfoService.pageRoomItemByQuery(page, roomQueryDTO);
        return Result.ok(page);
    }

    @Operation(summary = "根据ID查询房间详情", description = "根据房间ID查询房间详情信息")
    @GetMapping("/getDetailById")
    public Result<RoomDetailVO> getDetailById(@RequestParam Long id) {
        RoomDetailVO roomDetailVO = roomInfoService.getDetailById(id);
        return Result.ok(roomDetailVO);
    }

    @Operation(summary = "根据ID删除房间信息", description = "根据房间ID删除房间信息")
    @DeleteMapping("/removeById")
    public Result<RoomInfo> removeById(@RequestParam Long id) {
        roomInfoService.removeRoomById(id);
        return Result.ok();
    }

    @Operation(summary = "根据ID修改发布状态", description = "根据房间ID修改发布状态")
    @PostMapping("/updateReleaseStatusById")
    public Result<RoomInfo> updateReleaseStatusById(@RequestParam Long id, @RequestParam ReleaseStatus status) {
        roomInfoService.update(new LambdaUpdateWrapper<RoomInfo>().eq(RoomInfo::getId, id)
                .set(RoomInfo::getIsRelease, status));
        return Result.ok();
    }
}

