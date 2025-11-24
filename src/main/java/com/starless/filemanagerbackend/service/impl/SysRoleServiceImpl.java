package com.starless.filemanagerbackend.service.impl;

import com.starless.filemanagerbackend.entity.SysRole;
import com.starless.filemanagerbackend.dao.SysRoleDao;
import com.starless.filemanagerbackend.service.SysRoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;


/**
 * 角色表(SysRole)表服务实现类
 *
 * @author StarLess
 * @since 2025-08-25 14:25:45
 */
@Service
public class SysRoleServiceImpl implements SysRoleService {
    @Resource
    private SysRoleDao sysRoleDao;


}
