package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.CityInfo;
import com.nyh.lease.web.admin.mapper.CityInfoMapper;
import com.nyh.lease.web.admin.service.CityInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 城市信息Service实现类
 */
@Service
public class CityInfoServiceImpl extends ServiceImpl<CityInfoMapper, CityInfo> implements CityInfoService {

    @Autowired
    private CityInfoMapper cityInfoMapper;
}
