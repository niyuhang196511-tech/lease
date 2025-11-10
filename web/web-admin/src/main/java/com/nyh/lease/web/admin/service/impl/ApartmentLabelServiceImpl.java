package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.ApartmentLabel;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.mapper.ApartmentLabelMapper;
import com.nyh.lease.web.admin.service.ApartmentLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&标签关联表 Service 实现类
 */
@Service
public class ApartmentLabelServiceImpl extends ServiceImpl<ApartmentLabelMapper, ApartmentLabel> implements ApartmentLabelService {
    @Autowired
    private ApartmentLabelMapper apartmentLabelMapper;

    @Override
    public List<LabelInfo> findLabelInfoByItemIdAndItemType(Long itemId, ItemType itemType) {
        return apartmentLabelMapper.findLabelInfoByItemIdAndItemType(itemId, itemType);
    }

    /**
     * 根据公寓ID删除关联的标签信息
     *
     * @param apartmentId 公寓ID
     */
    @Override
    public void removeByApartmentId(Long apartmentId) {
        super.remove(new LambdaQueryWrapper<ApartmentLabel>().eq(ApartmentLabel::getApartmentId, apartmentId));

    }
}
