package com.starless.filemanagerbackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.starless.filemanagerbackend.entity.FileTable;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/**
 * (FileTable)表服务接口
 *
 * @author StarLess
 * @since 2025-08-25 14:25:42
 */
public interface FileTableService  {


    RestBean<?> addFile(MultipartFile file, String describle, String userid) throws IOException;
    //查询
    RestBean<?> searchFilesList(PageSearch pageSearch, String userid);

    RestBean<?> searchFilesListAll(PageSearch pageSearch);

    void download(String fileURL, String filethename, HttpServletResponse response) throws IOException;

    RestBean<?> editFile(String fileId, String fileName, String fileDescribe);

    RestBean<?> delFile(String fileid);
}
