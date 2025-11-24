package com.starless.filemanagerbackend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.starless.filemanagerbackend.entity.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 角色表(SysRole)表数据库访问层
 *
 * @author StarLess
 * @since 2025-08-25 14:25:45
 */
@Mapper
public interface SysRoleDao extends BaseMapper<SysRole> {

    String selectRoleNameById(Long userId);
}

