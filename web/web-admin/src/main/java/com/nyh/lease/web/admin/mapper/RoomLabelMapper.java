package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.entity.RoomLabel;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomLabelMapper extends BaseMapper<RoomLabel> {
    List<LabelInfo> findLabelInfoListByRoomId(Long roomId);
}
