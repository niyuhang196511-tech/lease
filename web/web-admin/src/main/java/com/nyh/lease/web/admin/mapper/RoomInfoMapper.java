package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nyh.lease.model.entity.RoomInfo;
import com.nyh.lease.web.admin.dto.room.RoomQueryDTO;
import com.nyh.lease.web.admin.vo.room.RoomItemVO;

/**
 * @author 28304
 * @date 2025/11/6
 * @description 房间信息 Mapper
 */
public interface RoomInfoMapper extends BaseMapper<RoomInfo> {
    IPage<RoomItemVO> pageRoomItemByQuery(IPage<RoomItemVO> page, RoomQueryDTO roomQueryDTO);
}
