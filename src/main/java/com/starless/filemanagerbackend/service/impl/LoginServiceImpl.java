package com.starless.filemanagerbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.userdetail.LoginUser;
import com.starless.filemanagerbackend.service.LoginService;
import com.starless.filemanagerbackend.utils.JwtUtil;
import com.starless.filemanagerbackend.utils.Log;
import com.starless.filemanagerbackend.utils.RedisCache;
import jakarta.annotation.Resource;
import jakarta.servlet.http.Cookie;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {

    @Resource
    private SysUserDao sysUserDao;

    @Resource
    private AuthenticationManager authenticationManager;

    @Resource
    private RedisCache redisCache;

    @Override
    public RestBean<?> login(SysUser user) {

        //AuthenticationManager authenticate进行用户认证
        UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        //认证未通过

        if(Objects.isNull(authenticate)){
            throw new RuntimeException("登录失败");
        }
        //认证通过 生成jwt存入ResponseResult
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();
        String userid = loginUser.getUser().getId().toString();
        String jwt = JwtUtil.createJWT(userid);
        //把完整信息存入redis userid 作为key
        Map<String,String > map=new HashMap<>();
        map.put("token",jwt);
        //用户完整信息存入redis
        redisCache.setCacheObject("login:" + userid, loginUser,7, TimeUnit.DAYS);
        return new RestBean<>(200,"登录成功",map);
    }

    @Override
    public RestBean<?> logout() {
        try {
            // 从 secure contextg 中获取用户信息
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            LoginUser loginuser = (LoginUser) authentication.getPrincipal();
            Long userId = loginuser.getUser().getId();

            // 清除 Redis 中的用户信息和Refresh Token
            redisCache.deleteObject("login:" + userId);

            Log.INFO("id:{}用户退出", userId);
            return RestBean.success("退出成功");
        } catch (Exception e) {
            return RestBean.error(400, "发生错误请联系管理员或重试");
        }
    }

    @Override
    public RestBean<?> register(SysUser sysUser) {
        //判断一下邮箱是否存在
        try {
            String email=sysUser.getEmail();
            String password=sysUser.getPassword();

            if (StringUtils.hasText(password) && StringUtils.hasText(email)) {
                LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
                queryWrapper.eq(SysUser::getEmail, email);
                SysUser sysUser1 = sysUserDao.selectOne(queryWrapper);
                if (sysUser1!=null) {
                    return RestBean.error(400, "该邮箱已被注册");
                }

                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                String encodedPassword = encoder.encode(password);

                int i = sysUserDao.register(email, encodedPassword,email);
                if (i <= 0) {
                    return RestBean.error(400, "注册失败，请重试");
                }
                //注册成功生成jwt

                return RestBean.success("注册成功",null);
            }
        }catch (Exception e){
            throw new RuntimeException("邮箱或者密码不能为空");
        }
        return RestBean.error("注册失败,请重试");
    }


}
