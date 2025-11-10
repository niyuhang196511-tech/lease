package com.nyh.lease.web.admin.vo.appointment;

import com.nyh.lease.model.entity.ApartmentInfo;
import com.nyh.lease.model.entity.ViewAppointment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
@Schema(description = "预约查看信息 VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AppointmentVO extends ViewAppointment {
    @Schema(description = "预约公寓信息")
    private ApartmentInfo apartmentInfo;
}
