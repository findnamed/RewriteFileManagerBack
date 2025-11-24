package com.starless.filemanagerbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.starless.filemanagerbackend.dao.SysMenuDao;
import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysMenu;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.userdetail.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Objects;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private SysUserDao sysUserDao;


    @Autowired
    private SysMenuDao sysMenuDao;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //查询用户信息

        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysUser::getEmail,username);
        SysUser user = sysUserDao.selectOne(queryWrapper);
        //TODO 查询用户对应权限信息
        if (Objects.isNull(user)){
            throw new RuntimeException("邮箱或密码错误");
        }

        List<String> list = sysMenuDao.selectPermsByUserId(user.getId());
        //把数据封装成UserDetails返回
        return new LoginUser(user,list);
    }
}
