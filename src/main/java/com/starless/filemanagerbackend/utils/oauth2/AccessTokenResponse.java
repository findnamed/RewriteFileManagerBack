package com.starless.filemanagerbackend.utils.oauth2;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 *
 * Token令牌 - 响应参数
 * @author starless
 * @since 2025-08-26
 * github的令牌响应参数
 */
public class AccessTokenResponse {
 
    @JsonProperty("access_token")
    private String accessToken;
 
    public String getAccessToken() {
        return accessToken;
    }
 
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}