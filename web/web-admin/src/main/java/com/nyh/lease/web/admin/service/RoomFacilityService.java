package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.entity.RoomFacility;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description 房间配套信息 Service
 */
public interface RoomFacilityService extends IService<RoomFacility> {

    /**
     * 根据房间 ID 删除配套信息
     *
     * @param roomId 房间 ID
     */
    void removeByRoomId(Long roomId);

    /**
     * 根据房间 ID 查询配套信息列表
     *
     * @param roomId 房间 ID
     * @return 配套信息列表
     */
    List<FacilityInfo> findFacilityInfoListByRoomId(Long roomId);
}
