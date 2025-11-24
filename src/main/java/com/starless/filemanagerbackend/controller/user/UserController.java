package com.starless.filemanagerbackend.controller.user;

import com.starless.filemanagerbackend.annotation.OperationLog;
import com.starless.filemanagerbackend.entity.request.UserEditRq;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.SysUserService;
import com.starless.filemanagerbackend.utils.JwtUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class UserController {

    @Resource
    private SysUserService sysUserService;



    //获取用户信息
    @GetMapping("/getUserInfo")
    public RestBean<?> getUserInfo(HttpServletRequest request) throws Exception {
        String RedisuserId = JwtUtil.getUserIDFromRequestGetID(request);
        return sysUserService.getUserDetail(RedisuserId);
    }


    //上传用户头像
    @PostMapping("/api/add/avatar")
    public RestBean<?> addAvatar(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws Exception {
        //获取用户上传id
        String userid = JwtUtil.getUserIDFromRequestGetID(request);
        return sysUserService.addAvatar(file, userid);
    }

    @PostMapping("/api/user/update")
    @OperationLog(action = "更新用户信息",level = "USER")
    public RestBean<?> updateUser(@RequestBody UserEditRq userEdit, HttpServletRequest request) throws Exception {
        //获取用户id
        String userid = JwtUtil.getUserIDFromRequestGetID(request);
        return sysUserService.updateUser(userEdit, userid);
    }

}
