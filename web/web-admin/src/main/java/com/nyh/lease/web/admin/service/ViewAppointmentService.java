package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.ViewAppointment;
import com.nyh.lease.web.admin.dto.appointment.AppointmentQueryDTO;
import com.nyh.lease.web.admin.vo.appointment.AppointmentVO;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
public interface ViewAppointmentService extends IService<ViewAppointment> {
    IPage<AppointmentVO> pageAppointmentByQuery(IPage<AppointmentVO> page, AppointmentQueryDTO appointmentQueryDTO);
}
