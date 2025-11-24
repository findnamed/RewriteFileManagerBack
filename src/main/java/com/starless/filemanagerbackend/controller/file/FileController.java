package com.starless.filemanagerbackend.controller.file;

import com.starless.filemanagerbackend.annotation.OperationLog;
import com.starless.filemanagerbackend.entity.request.FileDel;
import com.starless.filemanagerbackend.entity.request.FileEdit;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.FileTableService;
import com.starless.filemanagerbackend.utils.JudgFileRole;
import com.starless.filemanagerbackend.utils.JwtUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/file")
public class FileController {


    @Resource
    private FileTableService fileTableService;


    @Resource
    private JudgFileRole judgFileRole;

    //文件上传
    @PostMapping("/upload")
    public RestBean<?> uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("describe") String describe, HttpServletRequest request) throws Exception {
        //获取用户上传id
        String userid = JwtUtil.getUserIDFromRequestGetID(request);
        return fileTableService.addFile(file, describe, userid);
    }


    @GetMapping("/download")
    public void download(@RequestParam("fileurl") String fileURL,@RequestParam("filename") String filethename, HttpServletResponse response) throws IOException {
        fileTableService.download(fileURL,filethename,response);
    }

    //文件编辑
    @PostMapping("/edit")
    @OperationLog(action = "文件编辑")
    public RestBean<?> editFile(@RequestBody FileEdit fileEdit,HttpServletRequest request) throws Exception {
        //获取用户上传id

        String userid = JwtUtil.getUserIDFromRequestGetID(request);
        //权限校验
        if(judgFileRole.judgFileRole(userid,fileEdit.getFileId(),"system:file:edit")) {
            return fileTableService.editFile(fileEdit.getFileId(),fileEdit.getFileName(),fileEdit.getFileDescribe());
        }
        return RestBean.error("权限不足,操作无效");
    }

    //文件删除
    @PostMapping("/del")
    @OperationLog(action = "文件删除")
    public RestBean<?> delFile(@RequestBody FileDel fileId, HttpServletRequest request) throws Exception {
        //获取用户id
        String userid = JwtUtil.getUserIDFromRequestGetID(request);
        //权限校验
        if(judgFileRole.judgFileRole(userid,fileId.getFileId(),"system:file:del")) {
            return fileTableService.delFile(fileId.getFileId());
        }
        return RestBean.error("权限不足,操作无效");
    }

    //文件列表
    @PostMapping("/list")
    @OperationLog(action = "查询个人文件上传列表")
    public RestBean<?> displayFilesList(@RequestBody PageSearch pageSearch, HttpServletRequest request) throws Exception {
        String userid = JwtUtil.getUserIDFromRequestGetID(request);

        return fileTableService.searchFilesList(pageSearch, userid);
    }


}
