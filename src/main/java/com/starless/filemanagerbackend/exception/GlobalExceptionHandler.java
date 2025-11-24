package com.starless.filemanagerbackend.exception;

import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.utils.GetRealIP;
import com.starless.filemanagerbackend.utils.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.io.IOException;


//全局异常处理器
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler  {



    /**
     * 运行时异常处理
     */
    @ExceptionHandler(RuntimeException.class)
    public RestBean<?> handleRuntimeException(RuntimeException e) {

        Log.ERROR("运行时异常: ",e);
        if(e.getMessage()!=null){
            return RestBean.error(410, e.getMessage());
        }
        return RestBean.error();

    }

    /**
     * 自定义异常处理
     */
    @ExceptionHandler(CustomException.class)
    public RestBean<?> handleCustomException(CustomException e) {
        Log.ERROR("自定义异常: ",e);
        return RestBean.error(e.getCode(), e.getMessage());
    }

    /**
     * 异常处理
     */
    @ExceptionHandler(Exception.class)
    public RestBean<?> handleException(Exception e,  HttpServletRequest request) throws Exception {
        Log.ERROR("异常: ",e);
        String ip = GetRealIP.getRealIp(request);
        return RestBean.error(500, e.getMessage()+",访问IP:"+ip);
    }





}
