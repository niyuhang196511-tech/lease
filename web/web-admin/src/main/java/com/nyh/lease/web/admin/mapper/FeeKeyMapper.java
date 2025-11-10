package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nyh.lease.model.entity.FeeKey;
import com.nyh.lease.web.admin.vo.fee.FeeKeyVO;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/4
 * @description 杂费属性
 */
public interface FeeKeyMapper extends BaseMapper<FeeKey> {

    List<FeeKeyVO> feeList();
}
