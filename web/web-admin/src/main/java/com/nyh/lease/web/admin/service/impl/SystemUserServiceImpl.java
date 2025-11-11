package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.SystemPost;
import com.nyh.lease.model.entity.SystemUser;
import com.nyh.lease.model.enums.SystemUserType;
import com.nyh.lease.web.admin.dto.system.user.SystemUserQueryDTO;
import com.nyh.lease.web.admin.mapper.SystemUserMapper;
import com.nyh.lease.web.admin.service.SystemPostService;
import com.nyh.lease.web.admin.service.SystemUserService;
import com.nyh.lease.web.admin.vo.system.user.SystemUserItemVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 28304
 * @date 2025/11/11
 * @description
 */
@Service
public class SystemUserServiceImpl extends ServiceImpl<SystemUserMapper, SystemUser> implements SystemUserService {
    @Autowired
    private SystemUserMapper systemUserMapper;

    @Autowired
    private SystemPostService systemPostService;

    /**
     * 根据条件分页查询后台用户列表
     *
     * @param page               分页参数
     * @param systemUserQueryDTO 查询条件
     */
    @Override
    public IPage<SystemUserItemVO> pageSystemUserByQuery(IPage<SystemUserItemVO> page,
                                                         SystemUserQueryDTO systemUserQueryDTO) {
        return systemUserMapper.pageSystemUserByQuery(page, systemUserQueryDTO);
    }

    /**
     * 根据ID查询后台用户信息
     *
     * @param id 用户ID
     * @return 系统用户项VO
     */
    @Override
    public SystemUserItemVO getSystemUserById(Long id) {
        SystemUser systemUser = systemUserMapper.selectById(id);
        if (systemUser == null) {
            return null;
        }

        SystemPost systemPost = systemPostService.getById(systemUser.getPostId());

        SystemUserItemVO systemUserItemVO = new SystemUserItemVO();
        BeanUtils.copyProperties(systemUser, systemUserItemVO);
        systemUserItemVO.setPostName(systemPost.getName());
        return systemUserItemVO;
    }
}
