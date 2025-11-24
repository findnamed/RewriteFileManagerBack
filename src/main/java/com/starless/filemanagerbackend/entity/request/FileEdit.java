package com.starless.filemanagerbackend.entity.request;

import lombok.Data;

@Data
public class FileEdit {
    /**
     * 文件id
     */
    private String fileId;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 文件描述
     */
    private String fileDescribe;
}
