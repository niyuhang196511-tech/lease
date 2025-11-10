package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.ApartmentFeeValue;
import com.nyh.lease.web.admin.mapper.ApartmentFeeValueMapper;
import com.nyh.lease.web.admin.service.ApartmentFeeValueService;
import com.nyh.lease.web.admin.vo.fee.FeeValueVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&杂费关联表 Service 实现类
 */
@Service
public class ApartmentFeeValueServiceImpl extends ServiceImpl<ApartmentFeeValueMapper, ApartmentFeeValue> implements ApartmentFeeValueService {
    @Autowired
    private ApartmentFeeValueMapper apartmentFeeValueMapper;

    /**
     * 根据公寓ID查询杂费值列表
     *
     * @param apartmentId 公寓ID
     * @return 杂费值列表
     */
    @Override
    public List<FeeValueVO> findFeeValueByItemId(Long apartmentId) {
        return apartmentFeeValueMapper.findFeeValueByItemId(apartmentId);
    }

    @Override
    public void removeByApartmentId(Long apartmentId) {
        super.remove(new LambdaQueryWrapper<ApartmentFeeValue>().eq(ApartmentFeeValue::getApartmentId, apartmentId));
    }
}
