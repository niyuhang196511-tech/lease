package com.nyh.lease.web.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.SystemUser;
import com.nyh.lease.web.admin.dto.system.user.SystemUserQueryDTO;
import com.nyh.lease.web.admin.vo.system.user.SystemUserItemVO;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
public interface SystemUserService extends IService<SystemUser> {
    /**
     * 根据条件分页查询后台用户列表
     * @param page 分页参数
     * @param systemUserQueryDTO 查询条件
     */
    IPage<SystemUserItemVO> pageSystemUserByQuery(IPage<SystemUserItemVO> page, SystemUserQueryDTO systemUserQueryDTO);

    /**
     * 根据ID查询后台用户信息
     * @param id 用户ID
     * @return 系统用户项VO
     */
    SystemUserItemVO getSystemUserById(Long id);
}
