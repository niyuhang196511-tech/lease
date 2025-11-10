package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.LeaseAgreement;
import com.nyh.lease.web.admin.dto.agreement.AgreementQueryDTO;
import com.nyh.lease.web.admin.vo.agreement.AgreementVO;

/**
 * @author 28304
 * @date 2025/11/6
 * @description 租约 Service
 */
public interface LeaseAgreementService extends IService<LeaseAgreement> {
    IPage<AgreementVO> pageAgreementByQuery(IPage<AgreementVO> page, AgreementQueryDTO agreementQueryDTO);

    AgreementVO getAgreementById(Long id);
}
