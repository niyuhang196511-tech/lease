package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.ViewAppointment;
import com.nyh.lease.web.admin.dto.appointment.AppointmentQueryDTO;
import com.nyh.lease.web.admin.mapper.ViewAppointmentMapper;
import com.nyh.lease.web.admin.service.ViewAppointmentService;
import com.nyh.lease.web.admin.vo.appointment.AppointmentVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
@Service
public class ViewAppointmentServiceImpl extends ServiceImpl<ViewAppointmentMapper, ViewAppointment> implements ViewAppointmentService {

    @Autowired
    private ViewAppointmentMapper viewAppointmentMapper;

    @Override
    public IPage<AppointmentVO> pageAppointmentByQuery(IPage<AppointmentVO> page,
                                                       AppointmentQueryDTO appointmentQueryDTO) {
        return viewAppointmentMapper.pageAppointmentByQuery(page, appointmentQueryDTO);
    }
}
