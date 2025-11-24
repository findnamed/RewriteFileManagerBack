package com.starless.filemanagerbackend.service;

import com.starless.filemanagerbackend.entity.request.ResetPwdRq;
import com.starless.filemanagerbackend.entity.request.SendCodeRq;
import com.starless.filemanagerbackend.entity.response.RestBean;
import jakarta.mail.MessagingException;

import java.io.IOException;

public interface EmailService {
    RestBean<?> sendCodeEmail(SendCodeRq sendCodeRq) throws IOException, MessagingException;

    RestBean<?> resetPwd(ResetPwdRq resetPwdRq);
}
