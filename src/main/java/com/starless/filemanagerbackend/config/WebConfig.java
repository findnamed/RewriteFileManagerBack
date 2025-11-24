package com.starless.filemanagerbackend.config;

import com.starless.filemanagerbackend.utils.Log;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        // 配置本地文件系统中的图片目录
//        registry.addResourceHandler("/images/**")
//                .addResourceLocations("classpath:/load_file/imgs/");
//
//        // 配置其他静态资源目录
//        registry.addResourceHandler("/files/**")
//                .addResourceLocations("classpath:/load_file/files/");
//    }

    @Value("${file.upload_avatar_path}")   // yml 里配置的真实磁盘目录
    private String avatarDir;

    @Value("${file.upload_path}")   // yml 里配置的真实磁盘目录
    private String fileDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 头像访问  /images/**
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:" + Paths.get(avatarDir).toAbsolutePath() + File.separator);

        // 文件下载  /files/**
        registry.addResourceHandler("/files/**")
                .addResourceLocations("file:" + Paths.get(fileDir).toAbsolutePath() + File.separator);
    }


    //        200	OK	请求成功。一般用于GET与POST请求
//        201	Created	已创建。成功请求并创建了新的资源
//        202	Accepted	已接受。已经接受请求，但未处理完成
//        400	Bad Request	客户端错误，请求包含语法错误或无法完成请求
//        401	Unauthorized	请求要求用户的身份认证
//        403	Forbidden	服务器理解请求客户端的请求，但是拒绝执行此请求
//        404	Not Found	服务器无法根据客户端的请求找到资源（网页）
//        500	Internal Server Error	服务器内部错误，无法完成请求
//        501	Not Implemented	服务器不支持请求的功能，无法完成请求
//        503	Service Unavailable	由于超载或系统维护，服务器暂时的无法处理客户端的请求
}