package com.nyh.lease.web.admin.schedule;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.nyh.lease.model.entity.LeaseAgreement;
import com.nyh.lease.model.enums.LeaseStaus;
import com.nyh.lease.web.admin.service.LeaseAgreementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Component
public class ScheduleTasks {

    @Autowired
    private LeaseAgreementService leaseAgreementService;

    /**
     * cron表达式： 秒 分 时 日 月 周 年（可选）
     */
    @Scheduled(cron = "0 0 0 * * ?") // 每天凌晨12点执行一次
    public void updateLeaseStatusTask() {
        leaseAgreementService.update(
                new LambdaUpdateWrapper<LeaseAgreement>().lt(LeaseAgreement::getLeaseEndDate, new Date())
                        .in(LeaseAgreement::getStatus, LeaseStaus.SIGNED, LeaseStaus.WITHDRAWING)
                        .set(LeaseAgreement::getStatus, LeaseStaus.EXPIRED));
    }
}
