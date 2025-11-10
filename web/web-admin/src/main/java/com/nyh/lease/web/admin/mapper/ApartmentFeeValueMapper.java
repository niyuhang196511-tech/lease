package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.ApartmentFeeValue;
import com.nyh.lease.web.admin.vo.fee.FeeValueVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&杂费关联表 Mapper
 */
public interface ApartmentFeeValueMapper extends BaseMapper<ApartmentFeeValue> {
    List<FeeValueVO> findFeeValueByItemId(Long apartmentId);
}
