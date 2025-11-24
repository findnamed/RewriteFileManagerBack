package com.starless.filemanagerbackend.entity.vo;


import com.baomidou.mybatisplus.annotation.*;
import com.starless.filemanagerbackend.enums.FileType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.io.Serializable;

/**
 * (FileTable)实体类
 *
 * @author StarLess
 * @since 2025-08-25 14:25:41
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileTableVo implements Serializable {
    private static final long serialVersionUID = 609862826548939187L;
    /**
     * 文件id
     */
    @TableId
    private Long fileId;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 文件类型
     */
    private FileType fileType;
    /**
     * 上传者的nickname
     */
    private String nickName;
    /**
     * 文件路径
     */
    private String filePath;
    /**
     * 文件描述
     */
    private String fileDescribe;
    /**
     * 文件上传时间
     */
    private Date createTime;
    /**
     * 文件修改时间
     */
    private Date updateTime;




}

