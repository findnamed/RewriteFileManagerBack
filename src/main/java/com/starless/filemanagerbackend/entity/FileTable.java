package com.starless.filemanagerbackend.entity;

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
public class FileTable implements Serializable {
    private static final long serialVersionUID = 609862826548839187L;
    /**
     * 文件id
     */
    @TableId(type = IdType.AUTO)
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
     * 上传者ID
     */
    private Long userId;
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
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    /**
     * 是否删除
     */
    private Integer delFlag;
    /**
     * 是否公开
     */
    private Integer isPublic;
    /**
     * 乐观锁版本号
     */
    @Version
    private Integer version;
    /**
     * 文件修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;




}

