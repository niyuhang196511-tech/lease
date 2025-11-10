package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.entity.RoomLabel;
import com.nyh.lease.web.admin.mapper.RoomLabelMapper;
import com.nyh.lease.web.admin.service.RoomLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Service
public class RoomLabelServiceImpl extends ServiceImpl<RoomLabelMapper, RoomLabel> implements RoomLabelService {
    @Autowired
    private RoomLabelMapper roomLabelMapper;

    /**
     * 根据房间 ID 删除标签信息
     *
     * @param roomId 房间 ID
     */
    @Override
    public void removeByRoomId(Long roomId) {
        super.remove(new LambdaQueryWrapper<RoomLabel>().eq(RoomLabel::getRoomId, roomId));
    }

    /**
     * 根据房间 ID 查询标签信息列表
     *
     * @param roomId 房间 ID
     * @return 标签信息列表
     */
    @Override
    public List<LabelInfo> findLabelInfoListByRoomId(Long roomId) {
        return roomLabelMapper.findLabelInfoListByRoomId(roomId);
    }
}
