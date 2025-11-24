package com.starless.filemanagerbackend.entity.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class UserEditRq {


    /**
     * 用户名
     */
    @JsonProperty("nickName") //该注解用于将前端的nickName映射到后端的nickName字段
    private String nickName;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 性别
     */
    private String sex;
}
