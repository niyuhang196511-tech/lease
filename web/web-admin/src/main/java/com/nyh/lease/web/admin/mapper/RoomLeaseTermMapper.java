package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.LeaseTerm;
import com.nyh.lease.model.entity.RoomLeaseTerm;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomLeaseTermMapper extends BaseMapper<RoomLeaseTerm> {
    List<LeaseTerm> findLeaseTermListByRoomId(Long roomId);
}
