package com.starless.filemanagerbackend.entity.oauth2;

import lombok.Data;

@Data
public class GithubCallBackEntity {
    private String login;
    private Long id;
    private String avatar_url;
    private String gravatar_id;
    private String url;
    private String html_url;
    private String followers_url;
    private String following_url;
    private String gists_url;
    private String starred_url;
    private String subscriptions_url;
    private String organizations_url;
    private String repos_url;
    private String events_url;
    private String received_events_url;
    private String type;
    private Boolean site_admin;
    private String user_view_type;
    private String name;
}
