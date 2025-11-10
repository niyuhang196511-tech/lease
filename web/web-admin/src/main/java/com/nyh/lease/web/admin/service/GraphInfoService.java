package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.GraphInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.vo.graph.GraphVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 图片信息 Service
 */
public interface GraphInfoService extends IService<GraphInfo> {
    List<GraphVO> findGraphInfoByItemIdAndItemType(Long itemId, ItemType itemType);

    /**
     * 根据itemId和itemType删除图片信息
     *
     * @param itemId   关联项ID
     * @param itemType 关联项类型
     */
    void removeGraphByItemIdAndItemType(Long itemId, ItemType itemType);
}
