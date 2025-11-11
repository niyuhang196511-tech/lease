package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nyh.lease.model.entity.SystemUser;
import com.nyh.lease.web.admin.dto.system.user.SystemUserQueryDTO;
import com.nyh.lease.web.admin.vo.system.user.SystemUserItemVO;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
public interface SystemUserMapper extends BaseMapper<SystemUser> {
    IPage<SystemUserItemVO> pageSystemUserByQuery(IPage<SystemUserItemVO> page, SystemUserQueryDTO systemUserQueryDTO);
}
