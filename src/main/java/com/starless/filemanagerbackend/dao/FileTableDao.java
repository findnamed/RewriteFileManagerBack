package com.starless.filemanagerbackend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.starless.filemanagerbackend.entity.FileTable;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.vo.FileTableVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * (FileTable)表数据库访问层
 *
 * @author StarLess
 * @since 2025-08-25 14:25:39
 */
@Mapper
public interface FileTableDao extends BaseMapper<FileTable> {


    Integer addFile(String fileName, String filetype, String userid, String describe, String file_path,String is_public);

    IPage<FileTableVo> getFileList(Page<?> page, String search, String searchType,String userId);

    IPage<FileTableVo> getFileListAll(Page<?> page, String search, String searchType);

    int editFile(String fileId, String fileName, String describe);
}

