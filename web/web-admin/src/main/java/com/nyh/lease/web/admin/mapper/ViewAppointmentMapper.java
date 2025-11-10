package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nyh.lease.model.entity.ViewAppointment;
import com.nyh.lease.web.admin.dto.appointment.AppointmentQueryDTO;
import com.nyh.lease.web.admin.vo.appointment.AppointmentVO;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
public interface ViewAppointmentMapper extends BaseMapper<ViewAppointment> {
    IPage<AppointmentVO> pageAppointmentByQuery(IPage<AppointmentVO> page, AppointmentQueryDTO appointmentQueryDTO);
}
