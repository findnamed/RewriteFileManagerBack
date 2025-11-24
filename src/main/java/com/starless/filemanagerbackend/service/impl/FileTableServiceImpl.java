package com.starless.filemanagerbackend.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.starless.filemanagerbackend.dao.FileTableDao;
import com.starless.filemanagerbackend.entity.FileTable;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.vo.FileTableVo;
import com.starless.filemanagerbackend.service.FileTableService;
import com.starless.filemanagerbackend.utils.FileTypeDetector;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;
import org.springframework.util.StreamUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import static com.starless.filemanagerbackend.enums.FileType.getKeyByValue;


/**
 * (FileTable)表服务实现类
 *
 * @author StarLess
 * @since 2025-08-25 14:25:43
 */
@Service
public class FileTableServiceImpl implements FileTableService {

    //文件上传的路径
    @Value("${file.upload_path}")
    private String uploadPath;


    @Resource
    private FileTableDao fileTableDao;


//    @Override
//    public RestBean<?> addFile(MultipartFile file, String describle, String userid) throws IOException {
//        // 1. 解析 classpath 物理目录
//        Path classPathDir = Paths.get(
//                ResourceUtils.getFile(uploadPath).getAbsolutePath()
//        );
//        if (!Files.exists(classPathDir)) {
//            Files.createDirectories(classPathDir);
//        }
//
//        // 2. 基本校验
//        String originalName = file.getOriginalFilename();
//        if (!StringUtils.hasText(originalName)) {
//            return RestBean.error("文件名不能为空");
//        }
//
//        // 3. 扩展名 & UUID 新文件名
//        String extension = originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
//        String newFileName = UUID.randomUUID().toString().replace("-", "") + "FILENAME." + extension;
//
//        // 4. 写入 classpath
//        Path target = classPathDir.resolve(newFileName);
//        file.transferTo(target);
//
//        // 5. 业务入库（保持你原来逻辑）
//        String fileType = FileTypeDetector.getFileType(originalName);
//        int row = fileTableDao.addFile(originalName, fileType, userid, describle, newFileName, "1");
//        return row > 0 ? RestBean.success("上传成功", originalName)
//                : RestBean.error("文件上传失败");
//    }

    @Override
    public RestBean<?> addFile(MultipartFile file, String describle, String userid) throws IOException {
        //判一下文件
        // 设置上传至项目文件夹下的uploadFile文件夹中，没有文件夹则创建
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        //读取文件名
        String fileName = file.getOriginalFilename();
        //文件名不能为空
        if(!StringUtils.hasText(fileName)){
            return RestBean.error("文件名不能为空");
        }

        //文件名以点切割
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        //生成文件相关的uuid以此为文件名
        String filepath_name= (UUID.randomUUID().toString().replaceAll("-",""))+"FILENAME."+extension;

        file.transferTo(new File(dir.getAbsolutePath()+File.separator  + filepath_name));
        String filetype= FileTypeDetector.getFileType(fileName);
        Integer i = fileTableDao.addFile(fileName, filetype, userid, describle, filepath_name, "1");
        if(i>0){
            return RestBean.success("上传成功",fileName);
        }else {
            return RestBean.error("文件上传失败");
        }
    }

    @Override
    public RestBean<?> searchFilesList(PageSearch pageSearch, String userid) {
        if(pageSearch.getPageNum()<=0 || pageSearch.getPageSize()<=0){
            return RestBean.error("页码和页大小必须大于0");
        }
        Page<FileTableVo> page = new Page<>(pageSearch.getPageNum(), pageSearch.getPageSize());
        IPage<FileTableVo> ls= fileTableDao.getFileList(page,pageSearch.getSearch(),getKeyByValue(pageSearch.getSearchType()),userid);
        return RestBean.success("查询成功",ls);
    }

    @Override
    public RestBean<?> searchFilesListAll(PageSearch pageSearch) {
        if(pageSearch.getPageNum()<=0 || pageSearch.getPageSize()<=0){
            return RestBean.error("页码和页大小必须大于0");
        }
        Page<FileTableVo> page = new Page<>(pageSearch.getPageNum(), pageSearch.getPageSize());
        IPage<FileTableVo> ls= fileTableDao.getFileListAll(page,pageSearch.getSearch(),getKeyByValue(pageSearch.getSearchType()));
        return RestBean.success("查询成功",ls);
    }


    //文件下载
    @Override
    public void download(String fileURL, String fileName, HttpServletResponse response) throws IOException {
        // 1. 安全路径校验
        Path base = Paths.get(uploadPath);
        Path safePath = base.resolve(fileURL).normalize();
        if (!safePath.startsWith(base) || !Files.exists(safePath)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "文件不存在");
            return;
        }

        // 2. 文件名编码
        String encoded = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
//                .replaceAll("\\+", "%20");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename*=UTF-8''" + encoded);
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);

        // 3. 带缓冲的流复制
        try (InputStream in = new BufferedInputStream(Files.newInputStream(safePath));
             OutputStream out = response.getOutputStream()) {
            StreamUtils.copy(in, out);
        }
    }

    @Override
    public RestBean<?> editFile(String fileId, String fileName, String fileDescribe) {
        return fileTableDao.editFile(fileId,fileName,fileDescribe)>0?RestBean.success("编辑成功",null):RestBean.error("编辑失败");
    }

    @Override
    @Transactional
    public RestBean<?> delFile(String fileid) {
        //根据文件id获取文件路径名
        FileTable fileTable = fileTableDao.selectById(fileid);
        //要删除的文件名称
        String filePath = fileTable.getFilePath();

        File folder = new File(uploadPath,filePath);
        //查找文件是否存在
        if (!folder.exists()) {
            return RestBean.error("文件不存在，删除失败");
        }
        //删除文件
        if (folder.delete()) {
            //删除数据库记录
            int i = fileTableDao.deleteById(fileid);
            if(i>0){
                return RestBean.success("文件删除成功",null);
            }else {
                return RestBean.error("文件删除失败");
            }
        } else {
            return RestBean.error("文件删除失败");
        }
    }


}
