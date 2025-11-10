package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.AttrKey;
import com.nyh.lease.web.admin.mapper.AttrKeyMapper;
import com.nyh.lease.web.admin.service.AttrKeyService;
import com.nyh.lease.web.admin.vo.attr.AttrKeyVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Service
public class AttrKeyServiceImpl extends ServiceImpl<AttrKeyMapper, AttrKey> implements AttrKeyService {
    @Autowired
    private AttrKeyMapper attrKeyMapper;

    @Override
    public List<AttrKeyVO> attrList() {
        return attrKeyMapper.attrList();
    }
}
