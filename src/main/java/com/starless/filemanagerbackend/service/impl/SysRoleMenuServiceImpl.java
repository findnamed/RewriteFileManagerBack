package com.starless.filemanagerbackend.service.impl;

import com.starless.filemanagerbackend.entity.SysRoleMenu;
import com.starless.filemanagerbackend.dao.SysRoleMenuDao;
import com.starless.filemanagerbackend.service.SysRoleMenuService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;



/**
 * (SysRoleMenu)表服务实现类
 *
 * @author StarLess
 * @since 2025-08-25 14:25:46
 */
@Service
public class SysRoleMenuServiceImpl implements SysRoleMenuService {
    @Resource
    private SysRoleMenuDao sysRoleMenuDao;


}
