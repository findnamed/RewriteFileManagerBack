package com.starless.filemanagerbackend.controller.user;


import com.starless.filemanagerbackend.annotation.OperationLog;
import com.starless.filemanagerbackend.annotation.RateLimit;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.LoginService;


import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
@Slf4j
public class LoginController {

    @Resource
    private LoginService loginService;


    @PostMapping("/login")
    @RateLimit(limit = 5, message = "访问过于频繁")
    @OperationLog(action = "用户登录",level = "USER")
    public RestBean<?> login(@RequestBody SysUser user) {
        return loginService.login(user);
    }

    @GetMapping("/logout")
    public RestBean<?> logout() {
        return loginService.logout();
    }


    @PostMapping("/register")
    @RateLimit(limit = 5, message = "访问过于频繁")
    @OperationLog(action = "用户注册",level = "USER")
    public RestBean<?> register(@RequestBody SysUser user) {
        return loginService.register(user);
    }
}
