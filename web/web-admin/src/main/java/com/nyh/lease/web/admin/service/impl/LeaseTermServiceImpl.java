package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.LeaseTerm;
import com.nyh.lease.web.admin.mapper.LeaseTermMapper;
import com.nyh.lease.web.admin.service.LeaseTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/2
 * @description 租期管理
 */
@Service
public class LeaseTermServiceImpl extends ServiceImpl<LeaseTermMapper, LeaseTerm> implements LeaseTermService {
    @Autowired
    private LeaseTermMapper leaseTermMapper;
}
