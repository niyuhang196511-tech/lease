package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.*;
import com.nyh.lease.web.admin.dto.agreement.AgreementQueryDTO;
import com.nyh.lease.web.admin.mapper.LeaseAgreementMapper;
import com.nyh.lease.web.admin.service.*;
import com.nyh.lease.web.admin.vo.agreement.AgreementVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/6
 * @description 租约 Service 实现类
 */
@Service
public class LeaseAgreementServiceImpl extends ServiceImpl<LeaseAgreementMapper, LeaseAgreement> implements LeaseAgreementService {
    @Autowired
    private LeaseAgreementMapper leaseAgreementMapper;

    @Autowired
    private ApartmentInfoService apartmentInfoService;

    @Autowired
    private RoomInfoService roomInfoService;

    @Autowired
    private PaymentTypeService paymentTypeService;

    @Autowired
    private LeaseTermService leaseTermService;


    @Override
    public IPage<AgreementVO> pageAgreementByQuery(IPage<AgreementVO> page, AgreementQueryDTO agreementQueryDTO) {
        return leaseAgreementMapper.pageAgreementByQuery(page, agreementQueryDTO);
    }

    @Override
    public AgreementVO getAgreementById(Long id) {
        LeaseAgreement leaseAgreement = leaseAgreementMapper.selectById(id);
        if (leaseAgreement == null) {
            return null;
        }

        // 查询公寓信息
        ApartmentInfo apartmentInfo = apartmentInfoService.getById(leaseAgreement.getApartmentId());

        // 查询房间信息
        RoomInfo roomInfo = roomInfoService.getById(leaseAgreement.getRoomId());

        // 查询支付方式
        PaymentType paymentType = paymentTypeService.getById(leaseAgreement.getPaymentTypeId());

        // 查询租期
        LeaseTerm leaseTerm = leaseTermService.getById(leaseAgreement.getLeaseTermId());

        AgreementVO agreementVO = new AgreementVO();
        BeanUtils.copyProperties(leaseAgreement, agreementVO);
        agreementVO.setApartmentInfo(apartmentInfo);
        agreementVO.setRoomInfo(roomInfo);
        agreementVO.setPaymentType(paymentType);
        agreementVO.setLeaseTerm(leaseTerm);
        return agreementVO;
    }
}
