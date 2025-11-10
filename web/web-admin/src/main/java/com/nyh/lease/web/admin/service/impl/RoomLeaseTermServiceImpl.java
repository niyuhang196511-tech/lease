package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.LeaseTerm;
import com.nyh.lease.model.entity.RoomLeaseTerm;
import com.nyh.lease.web.admin.mapper.RoomLeaseTermMapper;
import com.nyh.lease.web.admin.service.RoomLeaseTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Service
public class RoomLeaseTermServiceImpl extends ServiceImpl<RoomLeaseTermMapper, RoomLeaseTerm> implements RoomLeaseTermService {
    @Autowired
    private RoomLeaseTermMapper roomLeaseTermMapper;

    /**
     * 根据房间ID删除对应的可选租期信息
     *
     * @param roomId 房间ID
     */
    @Override
    public void removeByRoomId(Long roomId) {
        super.remove(new LambdaUpdateWrapper<RoomLeaseTerm>().eq(RoomLeaseTerm::getRoomId, roomId));
    }

    /**
     * 根据房间ID查询租期列表
     *
     * @param roomId 房间ID
     * @return 租期列表
     */
    @Override
    public List<LeaseTerm> findLeaseTermListByRoomId(Long roomId) {
        return roomLeaseTermMapper.findLeaseTermListByRoomId(roomId);
    }
}
