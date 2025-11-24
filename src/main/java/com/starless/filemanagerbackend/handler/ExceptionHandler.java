package com.starless.filemanagerbackend.handler;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;

import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.utils.Log;
import com.starless.filemanagerbackend.utils.WebUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.IOException;

@Component
public class ExceptionHandler implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {

        // 1. 异常类型
        String exceptionType = authException.getClass().getSimpleName();

        // 2. 异常消息（最常见）
        String message = authException.getMessage();

        // 3. 根原因（可能嵌套）
        Throwable rootCause = authException.getCause();
        String rootMessage = rootCause == null ? null : rootCause.getMessage();

        // 4. 打印到文件（之前写好的工具）
        Log.ERROR("认证失败: type={}, message={}, root={}",
                exceptionType, message, rootMessage);

        RestBean<?> result =RestBean.error(HttpStatus.UNAUTHORIZED.value(),"用户认证失败，请重新登录");
        //处理异常
        String js = JSON.toJSONString(result);
        WebUtils.renderString(response,js);
    }






}
