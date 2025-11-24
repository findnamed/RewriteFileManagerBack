package com.starless.filemanagerbackend.service;

import com.starless.filemanagerbackend.entity.request.CollectionRq;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;

/**
 * (SysCollection)表服务接口
 *
 * @author StarLess
 * @since 2025-09-04 16:27:57
 */
public interface SysCollectionService {


    RestBean<?> addCollection(CollectionRq collectionRq, String userId);

    RestBean<?> getCollectionsByUserId(String userId, PageSearch pageSearch);
}
