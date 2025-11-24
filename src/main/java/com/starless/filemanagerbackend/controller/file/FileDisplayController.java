package com.starless.filemanagerbackend.controller.file;

import com.starless.filemanagerbackend.annotation.OperationLog;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.FileTableService;

import jakarta.annotation.Resource;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/file/display")
public class FileDisplayController {

    @Resource
    private FileTableService fileTableService;

    @RequestMapping("/all")
    @OperationLog(action = "浏览所有文件")
    public RestBean<?> displayFilesListAll(@RequestBody PageSearch pageSearch) throws Exception {

        return fileTableService.searchFilesListAll(pageSearch);
    }
}
