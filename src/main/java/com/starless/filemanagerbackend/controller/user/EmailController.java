package com.starless.filemanagerbackend.controller.user;


import com.starless.filemanagerbackend.annotation.RateLimit;
import com.starless.filemanagerbackend.entity.request.ResetPwdRq;
import com.starless.filemanagerbackend.entity.request.SendCodeRq;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.EmailService;
import jakarta.annotation.Resource;
import jakarta.mail.MessagingException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/email")
public class EmailController {


    @Resource
    private EmailService emailService;

    //发送邮件接口
    @PostMapping("/sendcode")
    @RateLimit(limit = 5, message = "访问过于频繁")
    public RestBean<?> sendEmail(@RequestBody SendCodeRq sendCodeRq) throws IOException, MessagingException {

        return emailService.sendCodeEmail(sendCodeRq);
    }

    @PostMapping("/retrieve/pwd")
    @RateLimit(limit = 5, message = "访问过于频繁")
    public RestBean<?> sendRetrievePwdEmail(@RequestBody ResetPwdRq resetPwdRq) throws IOException, MessagingException {

        return emailService.resetPwd(resetPwdRq);
    }
}
