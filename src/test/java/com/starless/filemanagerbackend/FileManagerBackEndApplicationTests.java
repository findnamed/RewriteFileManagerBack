package com.starless.filemanagerbackend;

import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysUser;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FileManagerBackEndApplicationTests {

    @Resource
    private SysUserDao sysUserDao;

    @Test
    void InsertUserTest(){
        SysUser sysUser = new SysUser();
        sysUser.setEmail("123");
        sysUser.setPassword("$2a$10$efY1Dpk3GB7tejcObYaGy.hFO45UjcSwxO4UvC1kSGHfeeIJvbS0i");
        sysUser.setUserName("测试");
        sysUserDao.insert(sysUser);
    }

    @Test
    void contextLoads() {
    }

    //插入并返回注册id测试
    @Test
    void InsertUserAndReturnIdTest(){
        SysUser sysUser = new SysUser();
        sysUser.setUserName("张三");
        sysUser.setAvatar("avatar.jpg");
        Integer i = sysUserDao.oauth2GithubRegister(sysUser);
        System.out.println(i);
        System.out.println("注册id为："+sysUser.getId());
    }

}
