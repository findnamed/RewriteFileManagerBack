package com.starless.filemanagerbackend.scheduled;


import com.starless.filemanagerbackend.utils.RedisCache;
import jakarta.annotation.Resource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
//定时缓存
@Component
public class Collectionscheduled {

    @Resource
    private RedisCache redisCache;

    //定时任务(每30分钟执行一次)
    @Scheduled(cron = "0 0/30 * * * ?")
    public void clearCollectionCache() {
        // 数据从redis写入数据库
        List<Object> collectionList = redisCache.getCacheList("collectionList");
        if(!collectionList.isEmpty()){
            //正常执行数据库写入
        }

    }



}
