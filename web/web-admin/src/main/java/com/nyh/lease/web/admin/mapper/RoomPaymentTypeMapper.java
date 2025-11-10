package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.PaymentType;
import com.nyh.lease.model.entity.RoomPaymentType;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomPaymentTypeMapper extends BaseMapper<RoomPaymentType> {
    List<PaymentType> findPaymentTypeListByRoomId(Long roomId);
}
