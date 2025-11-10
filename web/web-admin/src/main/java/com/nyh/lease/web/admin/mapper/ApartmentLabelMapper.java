package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.ApartmentLabel;
import com.nyh.lease.model.entity.LabelInfo;
import com.nyh.lease.model.enums.ItemType;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&标签关联表 Mapper
 */
public interface ApartmentLabelMapper extends BaseMapper<ApartmentLabel> {
    List<LabelInfo> findLabelInfoByItemIdAndItemType(Long itemId, ItemType itemType);
}
