package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.GraphInfo;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.vo.graph.GraphVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 图片信息 Mapper
 */
public interface GraphInfoMapper extends BaseMapper<GraphInfo> {
    List<GraphVO> findGraphInfoByItemIdAndItemType(Long itemId, ItemType itemType);
}
