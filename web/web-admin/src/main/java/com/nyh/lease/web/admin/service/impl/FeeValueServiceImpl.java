package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.FeeValue;
import com.nyh.lease.web.admin.mapper.FeeValueMapper;
import com.nyh.lease.web.admin.service.FeeValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Service
public class FeeValueServiceImpl extends ServiceImpl<FeeValueMapper, FeeValue> implements FeeValueService {
    @Autowired
    private FeeValueMapper feeValueMapper;
}
