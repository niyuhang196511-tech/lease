package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.DistrictInfo;
import com.nyh.lease.web.admin.mapper.DistrictInfoMapper;
import com.nyh.lease.web.admin.service.DistrictInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 区县信息Service实现类
 */
@Service
public class DistrictInfoServiceImpl extends ServiceImpl<DistrictInfoMapper, DistrictInfo> implements DistrictInfoService {
    @Autowired
    private DistrictInfoMapper districtInfoMapper;
}
