package com.starless.filemanagerbackend.entity.request;

import lombok.Data;

@Data
public class SendCodeRq {

    private String email;
    private String check_code;
}
