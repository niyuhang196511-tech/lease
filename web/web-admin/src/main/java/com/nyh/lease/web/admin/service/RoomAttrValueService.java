package com.nyh.lease.web.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.RoomAttrValue;
import com.nyh.lease.web.admin.vo.attr.AttrValueVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomAttrValueService extends IService<RoomAttrValue> {

    /**
     * 根据房间ID删除房间属性值关联信息
     *
     * @param roomId 房间ID
     */
    void removeByRoomId(Long roomId);

    /**
     * 根据房间ID查询属性值 VO 列表
     *
     * @param roomId 房间ID
     * @return 属性值 VO 列表
     */
    List<AttrValueVO> findAttrValueVOListByRoomId(Long roomId);
}
