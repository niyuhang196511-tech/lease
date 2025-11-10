package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.RoomAttrValue;
import com.nyh.lease.web.admin.vo.attr.AttrValueVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomAttrValueMapper extends BaseMapper<RoomAttrValue> {
    List<AttrValueVO> findAttrValueVOListByRoomId(Long roomId);
}
