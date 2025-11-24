package com.starless.filemanagerbackend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.starless.filemanagerbackend.entity.SysCollection;
import com.starless.filemanagerbackend.entity.vo.FileTableVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (SysCollection)表数据库访问层
 *
 * @author StarLess
 * @since 2025-09-04 16:27:57
 */
@Mapper
public interface SysCollectionDao extends BaseMapper<SysCollection> {



    IPage<FileTableVo> getCollectionList(Page<FileTableVo> page, String search, String searchType,String userId);

    int updateCollection(Long userId, Long fileId, Integer delFlag);

    SysCollection selectOneByUserIdAndFileId(String userId, String fileId);
}

