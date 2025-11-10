package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.GraphInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.mapper.GraphInfoMapper;
import com.nyh.lease.web.admin.service.GraphInfoService;
import com.nyh.lease.web.admin.vo.graph.GraphVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 图片信息 Service 实现类
 */
@Service
public class GraphInfoServiceImpl extends ServiceImpl<GraphInfoMapper, GraphInfo> implements GraphInfoService {
    @Autowired
    private GraphInfoMapper graphInfoMapper;

    @Override
    public List<GraphVO> findGraphInfoByItemIdAndItemType(Long itemId, ItemType itemType) {
        return graphInfoMapper.findGraphInfoByItemIdAndItemType(itemId, itemType);
    }

    /**
     * 根据itemId和itemType删除图片信息
     *
     * @param itemId   关联项ID
     * @param itemType 关联项类型
     */
    @Override
    public void removeGraphByItemIdAndItemType(Long itemId, ItemType itemType) {
        super.remove(new LambdaQueryWrapper<GraphInfo>().eq(GraphInfo::getItemType, ItemType.APARTMENT)
                .eq(GraphInfo::getItemId, itemId));
    }
}
