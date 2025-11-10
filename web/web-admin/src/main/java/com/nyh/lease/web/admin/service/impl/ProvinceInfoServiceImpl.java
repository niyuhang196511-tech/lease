package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.ProvinceInfo;
import com.nyh.lease.web.admin.mapper.ProvinceInfoMapper;
import com.nyh.lease.web.admin.service.ProvinceInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 省份信息Service实现类
 */
@Service
public class ProvinceInfoServiceImpl extends ServiceImpl<ProvinceInfoMapper, ProvinceInfo> implements ProvinceInfoService {

    @Autowired
    private ProvinceInfoMapper provinceInfoMapper;
}
