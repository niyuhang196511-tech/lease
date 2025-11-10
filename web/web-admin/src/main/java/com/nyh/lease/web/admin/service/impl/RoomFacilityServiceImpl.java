package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.entity.RoomFacility;
import com.nyh.lease.web.admin.mapper.RoomFacilityMapper;
import com.nyh.lease.web.admin.service.RoomFacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description 房间配套信息 Service 实现类
 */
@Service
public class RoomFacilityServiceImpl extends ServiceImpl<RoomFacilityMapper, RoomFacility> implements RoomFacilityService {
    @Autowired
    private RoomFacilityMapper roomFacilityMapper;

    /**
     * 根据房间 ID 删除配套信息
     *
     * @param roomId 房间 ID
     */
    @Override
    public void removeByRoomId(Long roomId) {
        super.remove(new LambdaQueryWrapper<RoomFacility>().eq(RoomFacility::getRoomId, roomId));
    }

    /**
     * 根据房间 ID 查询配套信息列表
     *
     * @param roomId 房间 ID
     * @return 配套信息列表
     */
    @Override
    public List<FacilityInfo> findFacilityInfoListByRoomId(Long roomId) {
        return roomFacilityMapper.findFacilityInfoListByRoomId(roomId);
    }
}
