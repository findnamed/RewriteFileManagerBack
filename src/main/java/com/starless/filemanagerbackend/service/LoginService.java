package com.starless.filemanagerbackend.service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.response.RestBean;
import org.apache.ibatis.annotations.Mapper;


public interface LoginService  {
    RestBean<?> login(SysUser user);

    RestBean<?> logout();

    RestBean<?> register(SysUser user);
}
