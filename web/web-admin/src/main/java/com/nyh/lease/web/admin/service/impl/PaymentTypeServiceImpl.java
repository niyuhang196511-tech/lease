package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.web.admin.mapper.PaymentTypeMapper;
import com.nyh.lease.web.admin.service.PaymentTypeService;
import com.nyh.lease.model.entity.PaymentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PaymentTypeServiceImpl extends ServiceImpl<PaymentTypeMapper, PaymentType> implements PaymentTypeService {
    @Autowired
    private PaymentTypeMapper paymentTypeMapper;
}
