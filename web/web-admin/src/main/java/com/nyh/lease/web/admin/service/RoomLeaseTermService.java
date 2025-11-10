package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.LeaseTerm;
import com.nyh.lease.model.entity.RoomLeaseTerm;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomLeaseTermService extends IService<RoomLeaseTerm> {

    /**
     * 根据房间ID删除对应的可选租期信息
     *
     * @param roomId 房间ID
     */
    void removeByRoomId(Long roomId);

    /**
     * 根据房间ID查询租期列表
     *
     * @param roomId 房间ID
     * @return 租期列表
     */
    List<LeaseTerm> findLeaseTermListByRoomId(Long roomId);
}
