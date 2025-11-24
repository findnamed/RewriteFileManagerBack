package com.starless.filemanagerbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.starless.filemanagerbackend.entity.SysCollection;
import com.starless.filemanagerbackend.dao.SysCollectionDao;
import com.starless.filemanagerbackend.entity.request.CollectionRq;
import com.starless.filemanagerbackend.entity.request.PageSearch;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.vo.FileTableVo;
import com.starless.filemanagerbackend.service.SysCollectionService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import static com.starless.filemanagerbackend.enums.FileType.getKeyByValue;


/**
 * (SysCollection)表服务实现类
 *
 * @author StarLess
 * @since 2025-09-04 16:27:57
 */
@Service
public class SysCollectionServiceImpl implements SysCollectionService {

    @Resource
    private SysCollectionDao sysCollectionDao;

    @Override
    public RestBean<?> addCollection(CollectionRq collectionRq, String userId) {
        //判断收藏列表里是否有这个
        SysCollection sysCollection = sysCollectionDao.selectOneByUserIdAndFileId(userId,collectionRq.getFileId());
        String msg;
        if(sysCollection!=null){
            if (sysCollection.getDelFlag() != 0) {
                sysCollection.setDelFlag(0);
                msg="收藏成功";
            } else {
                sysCollection.setDelFlag(1);
                msg="取消收藏成功";
            }

            int update = sysCollectionDao.updateCollection(sysCollection.getUserId(), sysCollection.getFileId(), sysCollection.getDelFlag());
            if(update<=0){
                return RestBean.error("操作失败");
            }

            return RestBean.success(msg,null);
        }else{
            SysCollection newCollection = new SysCollection();
            newCollection.setFileId(Long.valueOf(collectionRq.getFileId()));
            newCollection.setUserId(Long.valueOf(userId));
            newCollection.setDelFlag(0);
            sysCollectionDao.insert(newCollection);
            return RestBean.success("收藏成功",null);
        }

    }

    @Override
    public RestBean<?> getCollectionsByUserId(String userId, PageSearch pageSearch) {
        if(pageSearch.getPageNum()<=0 || pageSearch.getPageSize()<=0){
            return RestBean.error("页码和页大小必须大于0");
        }
        Page<FileTableVo> page = new Page<>(pageSearch.getPageNum(), pageSearch.getPageSize());
        IPage<FileTableVo> ls= sysCollectionDao.getCollectionList(page,pageSearch.getSearch(),getKeyByValue(pageSearch.getSearchType()),userId);
        return RestBean.success("查询成功",ls);
    }


}
