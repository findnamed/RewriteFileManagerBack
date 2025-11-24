package com.starless.filemanagerbackend.utils;

import com.starless.filemanagerbackend.dao.FileTableDao;
import com.starless.filemanagerbackend.dao.SysMenuDao;
import com.starless.filemanagerbackend.entity.FileTable;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JudgFileRole {

    @Resource
    private FileTableDao fileTableDao;

    @Resource
    private SysMenuDao sysMenuDao;

    public Boolean judgFileRole(String userid, String file_id, String role) {
        //判断该文件是否为用户上传
        FileTable fileTable = fileTableDao.selectById(file_id);

        if (fileTable == null) {
            // 记录不存在，直接返回 false 或抛业务异常
            throw new RuntimeException("文件不存在");
        }

        if (userid.equals((fileTable.getUserId()).toString())) {
            return true;
        }
        //获取权限列表
        List<String> list_perm = sysMenuDao.selectPermsByUserId(Long.valueOf(userid));
        return list_perm.contains(role);
    }
}
