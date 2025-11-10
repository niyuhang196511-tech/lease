package com.nyh.lease.web.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.RoomInfo;
import com.nyh.lease.web.admin.dto.room.RoomQueryDTO;
import com.nyh.lease.web.admin.dto.room.RoomSubmitDTO;
import com.nyh.lease.web.admin.vo.room.RoomDetailVO;
import com.nyh.lease.web.admin.vo.room.RoomItemVO;

/**
 * @author 28304
 * @date 2025/11/6
 * @description 房间信息 Service
 */
public interface RoomInfoService extends IService<RoomInfo> {
    /**
     * 保存或更新房间信息
     *
     * @param roomSubmitDTO 房间提交信息 DTO
     */
    void saveOrUpdateRoom(RoomSubmitDTO roomSubmitDTO);

    /**
     * 根据查询条件分页查询房间信息
     *
     * @param page         分页对象
     * @param roomQueryDTO 房间查询 DTO
     */
    IPage<RoomItemVO> pageRoomItemByQuery(IPage<RoomItemVO> page, RoomQueryDTO roomQueryDTO);

    /**
     * 根据房间ID查询房间详情信息
     *
     * @param id 房间ID
     * @return 房间详情 VO
     */
    RoomDetailVO getDetailById(Long id);

    /**
     * 根据房间ID删除房间信息
     * @param id 房间ID
     */
    void removeRoomById(Long id);
}
