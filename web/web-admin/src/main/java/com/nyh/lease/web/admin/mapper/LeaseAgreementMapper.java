package com.nyh.lease.web.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nyh.lease.model.entity.LeaseAgreement;
import com.nyh.lease.web.admin.dto.agreement.AgreementQueryDTO;
import com.nyh.lease.web.admin.vo.agreement.AgreementVO;

/**
 * @author 28304
 * @date 2025/11/6
 * @description
 */
public interface LeaseAgreementMapper extends BaseMapper<LeaseAgreement> {
    IPage<AgreementVO> pageAgreementByQuery(IPage<AgreementVO> page, AgreementQueryDTO agreementQueryDTO);
}
