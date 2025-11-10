package com.nyh.lease.web.admin.vo.agreement;

import com.nyh.lease.model.entity.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 28304
 * @date 2025/11/10
 * @description
 */
@Schema(description = "租约信息 VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class AgreementVO extends LeaseAgreement {
    @Schema(description = "签约公寓信息")
    private ApartmentInfo apartmentInfo;

    @Schema(description = "签约房间信息")
    private RoomInfo roomInfo;

    @Schema(description = "支付方式")
    private PaymentType paymentType;

    @Schema(description = "租期")
    private LeaseTerm leaseTerm;
}
