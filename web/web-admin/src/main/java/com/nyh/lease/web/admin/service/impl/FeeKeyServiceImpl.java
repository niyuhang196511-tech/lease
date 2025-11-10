package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.FeeKey;
import com.nyh.lease.web.admin.mapper.FeeKeyMapper;
import com.nyh.lease.web.admin.service.FeeKeyService;
import com.nyh.lease.web.admin.vo.fee.FeeKeyVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
@Service
public class FeeKeyServiceImpl extends ServiceImpl<FeeKeyMapper, FeeKey> implements FeeKeyService {
    @Autowired
    private FeeKeyMapper feeKeyMapper;

    @Override
    public List<FeeKeyVO> feeList() {
        return feeKeyMapper.feeList();
    }
}
