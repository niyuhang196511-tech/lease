package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.ApartmentFacility;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.enums.ItemType;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&设施关联表 Mapper
 */
public interface ApartmentFacilityMapper extends BaseMapper<ApartmentFacility> {
    List<FacilityInfo> findFacilityInfoByItemIdAndItemType(Long apartmentId, ItemType itemType);
}
