package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.ApartmentFacility;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.mapper.ApartmentFacilityMapper;
import com.nyh.lease.web.admin.service.ApartmentFacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&设施关联表 Service 实现类
 */
@Service
public class ApartmentFacilityServiceImpl extends ServiceImpl<ApartmentFacilityMapper, ApartmentFacility> implements ApartmentFacilityService {

    @Autowired

    private ApartmentFacilityMapper apartmentFacilityMapper;

    /**
     * 根据公寓ID查询设施信息列表
     *
     * @param apartmentId 公寓ID
     * @param itemType
     * @return 设施信息列表
     */
    @Override
    public List<FacilityInfo> findFacilityInfoByItemIdAndItemType(Long apartmentId, ItemType itemType) {
        return apartmentFacilityMapper.findFacilityInfoByItemIdAndItemType(apartmentId, itemType);
    }

    @Override
    public void removeByApartmentId(Long apartmentId) {
        super.remove(new LambdaQueryWrapper<ApartmentFacility>().eq(ApartmentFacility::getApartmentId, apartmentId));
    }
}
