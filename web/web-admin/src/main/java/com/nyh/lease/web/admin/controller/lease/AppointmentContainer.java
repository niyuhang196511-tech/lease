package com.nyh.lease.web.admin.controller.lease;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nyh.lease.common.result.Result;
import com.nyh.lease.model.entity.ViewAppointment;
import com.nyh.lease.model.enums.AppointmentStatus;
import com.nyh.lease.web.admin.dto.appointment.AppointmentQueryDTO;
import com.nyh.lease.web.admin.service.ViewAppointmentService;
import com.nyh.lease.web.admin.vo.appointment.AppointmentVO;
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
@Tag(name = "预约看房管理", description = "预约看房管理相关接口")
@RestController
@RequestMapping("/admin/appointment")
public class AppointmentContainer {

    @Autowired
    private ViewAppointmentService viewAppointmentService;

    @Operation(summary = "分页获取预约看房列表", description = "分页获取预约看房列表")
    @GetMapping("/page")
    public Result<IPage<AppointmentVO>> page(@RequestParam Long current, @RequestParam Long size,
                                             @ParameterObject AppointmentQueryDTO appointmentQueryDTO) {
        IPage<AppointmentVO> page = new Page<>(current, size);
        viewAppointmentService.pageAppointmentByQuery(page, appointmentQueryDTO);
        return Result.ok(page);
    }

    @Operation(summary = "根据id更新预约状态", description = "根据id更新预约状态")
    @PostMapping("/updateStatusById")
    public Result<ViewAppointment> updateStatusById(@RequestParam Long id, @RequestParam AppointmentStatus status) {
        viewAppointmentService.update(new LambdaUpdateWrapper<ViewAppointment>().eq(ViewAppointment::getId, id)
                .set(ViewAppointment::getAppointmentStatus, status));
        return Result.ok();
    }
}
