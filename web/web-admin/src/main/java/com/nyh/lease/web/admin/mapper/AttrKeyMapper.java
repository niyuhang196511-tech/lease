package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.AttrKey;
import com.nyh.lease.web.admin.vo.attr.AttrKeyVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description 房间基本属性
 */
public interface AttrKeyMapper extends BaseMapper<AttrKey> {
    List<AttrKeyVO> attrList();
}
