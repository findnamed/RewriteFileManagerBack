package com.starless.filemanagerbackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * (SysCollection)实体类
 *
 * @author StarLess
 * @since 2025-09-04 16:27:57
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysCollection implements Serializable {
    private static final long serialVersionUID = 944348141981346400L;
    @TableId(type = IdType.AUTO)
    private Long collectionId;

    private Long userId;

    private Integer delFlag;

    private Long fileId;


}

