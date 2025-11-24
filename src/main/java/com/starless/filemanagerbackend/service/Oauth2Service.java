package com.starless.filemanagerbackend.service;

import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.enums.OAuth2Provider;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public interface Oauth2Service {
    /**
     * 获取GitHub OAuth2授权URL
     * 生成唯一的state参数并创建授权请求链接
     * 将授权状态保存到Redis中用于后续验证，有效期10分钟
     *
     * @return 包含授权URL和state参数的RestBean响应
     */

    RestBean<?> getGithubAuthorizeUrl();

    /**
     * 处理GitHub OAuth2回调
     * 验证state参数有效性，使用授权码交换访问令牌并获取用户信息
     * 若用户已绑定则自动登录并生成JWT令牌，否则引导用户完成注册
     *
     * @param code     GitHub授权成功返回的授权码
     * @param response HTTP响应对象，用于设置Cookie和执行重定向
     * @return 包含处理结果的RestBean响应
     * @throws IOException 执行重定向操作时可能抛出的异常
     */
    RestBean<?> handleGithubCallback(String code, HttpServletResponse response);
}
