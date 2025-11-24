package com.starless.filemanagerbackend.utils.updateRedis;

import com.starless.filemanagerbackend.dao.SysMenuDao;
import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.userdetail.LoginUser;
import com.starless.filemanagerbackend.exception.CustomException;
import com.starless.filemanagerbackend.utils.RedisCache;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

//更新用户数据到Redis
@Component
public class UpdateUserDataToRedis {

    @Resource
    private SysUserDao sysUserDao;
    @Resource
    private SysMenuDao sysMenuDao;

    @Resource
    private RedisCache redisCache;

    public void updateUserData(String userId) {
        try {
            SysUser user = sysUserDao.selectById(Long.valueOf(userId));
            LoginUser loginUser = new LoginUser();
            loginUser.setUser(user);
            loginUser.setPermissionsList(sysMenuDao.selectPermsByUserId(Long.valueOf(userId)));
            redisCache.setCacheObject("login:" + userId, loginUser,7, TimeUnit.DAYS);

        }catch (Exception e){
            throw new CustomException("更新用户数据到Redis失败");
        }
    }
}
