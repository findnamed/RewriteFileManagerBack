package com.starless.filemanagerbackend.entity.request;

import lombok.Data;

@Data
public class ResetPwdRq {
    private String email;
    private String code;
    private String newPassword;
}
