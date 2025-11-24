package com.starless.filemanagerbackend.controller.file;

import com.starless.filemanagerbackend.annotation.OperationLog;
import com.starless.filemanagerbackend.annotation.RateLimit;
import com.starless.filemanagerbackend.entity.request.CollectionRq;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.SysCollectionService;
import com.starless.filemanagerbackend.utils.JwtUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/collection")
public class CollectionController {

    @Resource
    private SysCollectionService sysCollectionService;

    @PostMapping("/add")
    @OperationLog(action = "添加收藏/取消收藏")
    @RateLimit(limit = 5, message = "访问过于频繁")
    public RestBean<?> addCollection(@RequestBody CollectionRq collectionRq, HttpServletRequest request) throws Exception {
        String userId = JwtUtil.getUserIDFromRequestGetID(request);
        return sysCollectionService.addCollection(collectionRq,userId);
    }

    @PostMapping("/list")
    @OperationLog(action = "查询收藏列表")
    public RestBean<?> getCollections(@RequestBody PageSearch pageSearch, HttpServletRequest request) throws Exception {
        String userId = JwtUtil.getUserIDFromRequestGetID(request);
        return sysCollectionService.getCollectionsByUserId(userId, pageSearch);
    }
}
