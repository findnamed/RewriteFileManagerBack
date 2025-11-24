package com.starless.filemanagerbackend.entity.response;

import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//统一返回类
@Data
public class RestBean<T> {
    private Integer status;
    private String message;
    private T data;

    public RestBean(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static <T> RestBean<T> success() {
        return new RestBean<>(200, "请求成功", null);
    }

    public static <T> RestBean<T> success(T data) {
        return new RestBean<>(200, "请求成功",data);
    }

    public  static <T> RestBean<T> success(String message, T data) {
        return new RestBean<>(200, message, data);
    }

    public static <T> RestBean<T> success(Integer status, String message, T data) {
        return new RestBean<>(status, message, data);
    }
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public static <T> RestBean<T>  error() {

        return new RestBean<>(400, "请求失败", null);
    }
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public static <T> RestBean<T>  error(Integer status, String message) {
        return new RestBean<>(status, message, null);
    }
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public static <T> RestBean<T> error(String message) {
        return new RestBean<>(400, message, null);
    }


}
