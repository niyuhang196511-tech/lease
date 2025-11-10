package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.AttrValue;
import com.nyh.lease.web.admin.mapper.AttrValueMapper;
import com.nyh.lease.web.admin.service.AttrValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Service
public class AttrValueServiceImpl extends ServiceImpl<AttrValueMapper, AttrValue> implements AttrValueService {
    @Autowired
    private AttrValueMapper attrValueMapper;
}
