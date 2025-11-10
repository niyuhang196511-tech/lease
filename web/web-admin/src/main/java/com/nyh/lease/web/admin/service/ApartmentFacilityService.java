package com.nyh.lease.web.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.ApartmentFacility;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.enums.ItemType;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&设施关联表 Service
 */
public interface ApartmentFacilityService extends IService<ApartmentFacility> {
    /**
     * 根据公寓ID查询设施信息列表
     *
     * @param apartmentId 公寓ID
     * @return 设施信息列表
     */
    List<FacilityInfo> findFacilityInfoByItemIdAndItemType(Long apartmentId, ItemType itemType);

    void removeByApartmentId(Long apartmentId);
}
