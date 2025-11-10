package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.FeeKey;
import com.nyh.lease.web.admin.vo.fee.FeeKeyVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description
 */
public interface FeeKeyService extends IService<FeeKey> {
    List<FeeKeyVO> feeList();
}
