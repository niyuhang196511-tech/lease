package com.nyh.lease.web.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.entity.RoomLabel;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/7
 * @description
 */
public interface RoomLabelService extends IService<RoomLabel> {
    /**
     * 根据房间 ID 删除标签信息
     *
     * @param roomId 房间 ID
     */
    void removeByRoomId(Long roomId);

    /**
     * 根据房间 ID 查询标签信息列表
     *
     * @param roomId 房间 ID
     * @return 标签信息列表
     */
    List<LabelInfo> findLabelInfoListByRoomId(Long roomId);
}
