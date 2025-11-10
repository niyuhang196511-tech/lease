package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.ApartmentFeeValue;
import com.nyh.lease.web.admin.vo.fee.FeeValueVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓&杂费关联表 Service
 */
public interface ApartmentFeeValueService extends IService<ApartmentFeeValue> {
    /**
     * 根据公寓ID查询杂费值列表
     *
     * @param apartmentId 公寓ID
     * @return 杂费值列表
     */
    List<FeeValueVO> findFeeValueByItemId(Long apartmentId);

    void removeByApartmentId(Long apartmentId);
}
