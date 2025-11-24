package com.starless.filemanagerbackend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.response.RestBean;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 用户表(SysUser)表数据库访问层
 *
 * @author StarLess
 * @since 2025-08-25 14:25:46
 */
@Mapper
public interface SysUserDao extends BaseMapper<SysUser> {

        Integer register(String email, String password,String nickname);
        //查找对应的头像url头像是否存在
        String getAvatarById(Long userId);


        int updateAvatarById(String avatar, Long userId);


        //判断用户名是否存在
        SysUser isUserNameExist(String userName);


        //oauth2注册
        Integer oauth2GithubRegister(@Param("user") SysUser user);

        int updateUserDataById(String nickname, String phonenumber,String sex,String email, Long userId);



        //重置密码
        int resetPassword(String password, String email);
}

