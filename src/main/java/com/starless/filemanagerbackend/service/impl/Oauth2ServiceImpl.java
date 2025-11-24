package com.starless.filemanagerbackend.service.impl;

import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.oauth2.GithubCallBackEntity;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.enums.OAuth2Provider;
import com.starless.filemanagerbackend.service.Oauth2Service;
import com.starless.filemanagerbackend.utils.JwtUtil;
import com.starless.filemanagerbackend.utils.Log;
import com.starless.filemanagerbackend.utils.oauth2.AccessTokenResponse;
import com.starless.filemanagerbackend.utils.updateRedis.UpdateUserDataToRedis;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.Map;

@Service
public class Oauth2ServiceImpl implements Oauth2Service {

    @Resource
    private SysUserDao sysUserDao;


    @Resource
    private UpdateUserDataToRedis updateUserDataToRedis;
    /**
     * 获取GitHub OAuth2授权URL
     * 生成唯一的state参数并创建授权请求链接
     * 将授权状态保存到Redis中用于后续验证，有效期10分钟
     *
     * @return 包含授权URL和state参数的RestBean响应
     */
    @Value("${server.port}")
    private String port;

    @Value("${github.client.id}")
    private String GithubclientId;

    @Value("${github.client.secret}")
    private String GithubClientSecret;

    @Override
    public RestBean<?> getGithubAuthorizeUrl() {
        String authorize_uri = "https://github.com/login/oauth/authorize";
        String redirect_uri = "http://localhost:"+port+"/oauth/github/callback";
        String url=authorize_uri+"?client_id="+GithubclientId+"&redirect_uri="+redirect_uri;
        return RestBean.success("获取成功",url);
    }

    /**
     * 处理OAuth2回调
     * 验证state参数防止CSRF攻击，使用授权码获取访问令牌及用户信息
     * 若用户已绑定本地账户则自动登录，否则引导至注册完善页面
     *
     * @param code     授权码，OAuth2服务提供商在用户授权成功后返回的临时凭证
     * @param response HTTP响应对象，用于设置Cookie和执行重定向操作
     * @return 包含处理结果的RestBean对象，登录成功或重定向信息
     */
    @Override
    public RestBean<?> handleGithubCallback(String code,  HttpServletResponse response) {
        Log.INFO("收到回调，code: {}, response: {}", code, response);
        try {
            // 使用RestTemplate来发送HTTP请求
            RestTemplate restTemplate = new RestTemplate();
            // 获取Token的Url
            String tokenUrl = "https://github.com/login/oauth/access_token" +
                    "?client_id=" + GithubclientId +
                    "&client_secret=" + GithubClientSecret +
                    "&code=" + code;
            // 发送请求获取访问令牌
            // 使用restTemplate向GitHub发送请求，获取Token
            AccessTokenResponse tokenResponse = restTemplate.postForObject(tokenUrl, null, AccessTokenResponse.class);
            // 从响应体中获取Token数据
            if (tokenResponse == null) {
                return RestBean.error(400, "获取访问令牌失败");
            }
            String accessToken = tokenResponse.getAccessToken();
// 携带Token向GitHub发送请求
            String apiUrl = "https://api.github.com/user";

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "token " + accessToken);
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<GithubCallBackEntity> githubResponse = restTemplate.exchange(apiUrl, HttpMethod.GET, entity, GithubCallBackEntity.class);

            // 处理GitHub返回的用户信息

            //----处理登录或注册逻辑----
            String jwt;
            SysUser user=sysUserDao.isUserNameExist(githubResponse.getBody().getLogin());
            if(user!=null){
                //更新数据
                updateUserDataToRedis.updateUserData(String.valueOf(user.getId()));
                //jwt生成
                jwt = JwtUtil.createJWT(String.valueOf(user.getId()));
            }else{
                SysUser sysUser_register = new SysUser();
                sysUser_register.setUserName(githubResponse.getBody().getLogin());
                sysUser_register.setAvatar(githubResponse.getBody().getAvatar_url());
                Integer i = sysUserDao.oauth2GithubRegister(sysUser_register);
                if(i<=0){
                    return RestBean.error("第三方登录失败，请重试");
                }
                //更新数据
                updateUserDataToRedis.updateUserData(String.valueOf(sysUser_register.getId()));
                jwt = JwtUtil.createJWT(String.valueOf(sysUser_register.getId()));
            }

            // 重定向回前端并把 jwt 拼在 hash 里，前端好拿
            response.sendRedirect("http://localhost:8080/login?token="+jwt);
//            resp.sendRedirect("http://localhost:5173/#/oauth?token=" + jwt);
            return RestBean.success("第三方登录成功", githubResponse.getBody());
        } catch (Exception e) {
            Log.ERROR("处理{}回调时发生错误", e);
            RestBean.error(500, "第三方登录失败: " + e.getMessage());
        }
        return RestBean.error(500, "第三方登录失败");
    }

}
