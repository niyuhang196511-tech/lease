package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.PaymentType;
import com.nyh.lease.model.entity.RoomPaymentType;
import com.nyh.lease.web.admin.mapper.RoomPaymentTypeMapper;
import com.nyh.lease.web.admin.service.RoomPaymentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Service
public class RoomPaymentTypeServiceImpl extends ServiceImpl<RoomPaymentTypeMapper, RoomPaymentType> implements RoomPaymentTypeService {
    @Autowired
    private RoomPaymentTypeMapper roomPaymentTypeMapper;

    /**
     * 根据房间 ID 删除房间支付方式关联信息
     *
     * @param roomId 房间 ID
     */
    @Override
    public void removeByRoomId(Long roomId) {
        super.remove(new LambdaQueryWrapper<RoomPaymentType>().eq(RoomPaymentType::getRoomId, roomId));
    }

    /**
     * 根据房间 ID 查询支付方式列表
     *
     * @param roomId 房间 ID
     * @return 支付方式列表
     */
    @Override
    public List<PaymentType> findPaymentTypeListByRoomId(Long roomId) {
        return roomPaymentTypeMapper.findPaymentTypeListByRoomId(roomId);
    }
}
