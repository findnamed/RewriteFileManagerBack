package com.starless.filemanagerbackend.entity.request;

import lombok.Data;

@Data
public class PageSearch {
    //页码
    private Integer pageNum=1;
    //每页数量
    private Integer pageSize=10;
    //搜索内容
    private String search;
    //搜索类型
    private String searchType;
    //搜索内容是否公开(查找自己上传的还是 公共的) 默认公开
    private Integer isPublic=1;

}
