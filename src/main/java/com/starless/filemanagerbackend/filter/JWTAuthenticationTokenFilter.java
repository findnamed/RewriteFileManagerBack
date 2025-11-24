package com.starless.filemanagerbackend.filter;

import com.alibaba.fastjson2.JSONObject;

import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.userdetail.LoginUser;
import com.starless.filemanagerbackend.utils.JwtUtil;
import com.starless.filemanagerbackend.utils.RedisCache;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Resource;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

@Component
@Slf4j
public class JWTAuthenticationTokenFilter extends OncePerRequestFilter {

    @Resource
    private RedisCache redisCache;


    // Define a whitelist of URIs that do not require token authentication
//    private static final List<String> WHITELIST = Arrays.asList(
//            "/api/sys/test"
//
//            // Add other URIs as needed
//    );


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {



        // Check if the request URI is in the whitelist
//        if (WHITELIST.contains(requestURI)) {
//            //放行
//            System.out.println("已执行");
//            filterChain.doFilter(request,response);
//            return;
//        }
        response.setCharacterEncoding("UTF-8");
        String token = request.getHeader("Authorization");
//        if (StringUtils.isEmpty(token)) {
//            filterChain.doFilter(request, response);
//            return;
//        }
        //如果token为空，直接放行
        if (!StringUtils.hasText(token)) {
            //放行
            filterChain.doFilter(request, response);
            return;
        }
        String userId;

        try {
            //解析jwt
            Claims claims = JwtUtil.parseJWT(token);
            userId = claims.getSubject();
        } catch (Exception e) {
            //解析失败抛出异常
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(JSONObject.toJSONString(RestBean.error(400, "token非法")));
            return;
//            throw new RuntimeException("token非法");
        }
        String redisKey = "login:" + userId;
        LoginUser loginUser = redisCache.getCacheObject(redisKey);
        if (Objects.isNull(loginUser)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(JSONObject.toJSONString(RestBean.error(400, "token无效，请重新登录")));
            return;
//            throw new RuntimeException("用户未登录");

        }
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        filterChain.doFilter(request, response);
    }
}
