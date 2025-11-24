package com.starless.filemanagerbackend.service;

import com.starless.filemanagerbackend.entity.request.UserEditRq;
import com.starless.filemanagerbackend.entity.response.RestBean;
import org.springframework.web.multipart.MultipartFile;

/**
 * 用户表(SysUser)表服务接口
 *
 * @author StarLess
 * @since 2025-08-25 14:25:46
 */

public interface SysUserService {


    RestBean<?> getUserDetail(String redisuserId);

    RestBean<?> addAvatar(MultipartFile file, String userid) throws Exception;

    RestBean<?> updateUser(UserEditRq userEdit, String userid);
}
