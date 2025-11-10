package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.FacilityInfo;
import com.nyh.lease.web.admin.mapper.FacilityInfoMapper;
import com.nyh.lease.web.admin.service.FacilityInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/3
 * @description 配套信息 Service 实现类
 */
@Service
public class FacilityInfoServiceImpl extends ServiceImpl<FacilityInfoMapper, FacilityInfo> implements FacilityInfoService {
    @Autowired
    private FacilityInfoMapper facilityInfoMapper;
}
