package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.entity.RoomFacility;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description 房间配套信息 Mapper
 */
public interface RoomFacilityMapper extends BaseMapper<RoomFacility> {
    List<FacilityInfo> findFacilityInfoListByRoomId(Long roomId);
}
