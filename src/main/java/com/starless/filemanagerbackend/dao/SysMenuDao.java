package com.starless.filemanagerbackend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.starless.filemanagerbackend.entity.SysMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 菜单表(SysMenu)表数据库访问层
 *
 * @author StarLess
 * @since 2025-08-25 14:25:44
 */
@Mapper
public interface SysMenuDao extends BaseMapper<SysMenu> {


    List<String> selectPermsByUserId(Long id);


    List<String> selectMenuNameTreeByUserId(Long id);
}

