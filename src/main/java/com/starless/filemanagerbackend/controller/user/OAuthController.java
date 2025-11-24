package com.starless.filemanagerbackend.controller.user;

import com.starless.filemanagerbackend.annotation.RateLimit;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.Oauth2Service;
import com.starless.filemanagerbackend.utils.Log;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

@RestController
public class OAuthController {
    @Value("${github.client.id}")
    private String clientId;

    @Value("${github.client.secret}")
    private String clientSecret;

    @Resource
    private Oauth2Service oAuth2Service;

    /**
     * 获取GitHub授权URL
     * @return
     */

    @RateLimit(limit = 5, message = "访问过于频繁")
    @GetMapping("/oauth/github/authorize")
    public RestBean<?> getGithubAuthorizeUrl() {
        return oAuth2Service.getGithubAuthorizeUrl();
    }

    //github的回调处理
    @GetMapping("/oauth/github/callback")
    public RestBean<?> handleGithubCallback(@RequestParam("code") String code,
                                                 HttpServletResponse response) throws IOException {

        return oAuth2Service.handleGithubCallback(code, response);
    }


}
