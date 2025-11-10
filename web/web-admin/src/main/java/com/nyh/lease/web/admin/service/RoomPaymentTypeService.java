package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.PaymentType;
import com.nyh.lease.model.entity.RoomPaymentType;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomPaymentTypeService extends IService<RoomPaymentType> {
    /**
     * 根据房间 ID 删除房间支付方式关联信息
     * @param roomId 房间 ID
     */
    void removeByRoomId(Long roomId);

    /**
     * 根据房间 ID 查询支付方式列表
     * @param roomId 房间 ID
     * @return 支付方式列表
     */
    List<PaymentType> findPaymentTypeListByRoomId(Long roomId);
}
