package com.nyh.lease.web.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.ApartmentLabel;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.enums.ItemType;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&标签关联表 Service
 */
public interface ApartmentLabelService extends IService<ApartmentLabel> {
    List<LabelInfo> findLabelInfoByItemIdAndItemType(Long itemId, ItemType itemType);

    /**
     * 根据公寓ID删除关联的标签信息
     *
     * @param apartmentId 公寓ID
     */
    void removeByApartmentId(Long apartmentId);
}
