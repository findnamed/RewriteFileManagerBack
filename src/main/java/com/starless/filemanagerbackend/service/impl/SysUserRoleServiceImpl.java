package com.starless.filemanagerbackend.service.impl;

import com.starless.filemanagerbackend.entity.SysUserRole;
import com.starless.filemanagerbackend.dao.SysUserRoleDao;
import com.starless.filemanagerbackend.service.SysUserRoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;



/**
 * (SysUserRole)表服务实现类
 *
 * @author StarLess
 * @since 2025-08-25 14:25:47
 */
@Service
public class SysUserRoleServiceImpl implements SysUserRoleService {
    @Resource
    private SysUserRoleDao sysUserRoleDao;


}
