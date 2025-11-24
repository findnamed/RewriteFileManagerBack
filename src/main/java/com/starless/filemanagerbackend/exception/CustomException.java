package com.starless.filemanagerbackend.exception;

import lombok.Getter;
//自定义异常处理器
@Getter
public class CustomException extends RuntimeException{

    private Integer code;
    public String msg;

    public CustomException(String msg) {
        super(msg);
        this.code=500;
    }

    public CustomException(Integer code, String msg) {
        super(msg);
        this.code = code;

    }


}
