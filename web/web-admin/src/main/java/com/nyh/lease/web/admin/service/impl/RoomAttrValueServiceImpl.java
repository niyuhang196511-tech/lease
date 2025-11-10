package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.RoomAttrValue;
import com.nyh.lease.web.admin.mapper.RoomAttrValueMapper;
import com.nyh.lease.web.admin.service.RoomAttrValueService;
import com.nyh.lease.web.admin.vo.attr.AttrValueVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
@Service
public class RoomAttrValueServiceImpl extends ServiceImpl<RoomAttrValueMapper, RoomAttrValue> implements RoomAttrValueService {
    @Autowired
    private RoomAttrValueMapper roomAttrValueMapper;

    /**
     * 根据房间ID删除房间属性值关联信息
     *
     * @param roomId 房间ID
     */
    @Override
    public void removeByRoomId(Long roomId) {
        super.remove(new LambdaUpdateWrapper<RoomAttrValue>().eq(RoomAttrValue::getRoomId, roomId));
    }

    /**
     * 根据房间ID查询属性值 VO 列表
     *
     * @param roomId 房间ID
     * @return 属性值 VO 列表
     */
    @Override
    public List<AttrValueVO> findAttrValueVOListByRoomId(Long roomId) {
        return roomAttrValueMapper.findAttrValueVOListByRoomId(roomId);
    }
}
