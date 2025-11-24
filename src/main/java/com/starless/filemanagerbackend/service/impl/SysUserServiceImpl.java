package com.starless.filemanagerbackend.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.starless.filemanagerbackend.dao.SysMenuDao;
import com.starless.filemanagerbackend.dao.SysRoleDao;
import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.request.UserEditRq;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.entity.userdetail.LoginUser;
import com.starless.filemanagerbackend.service.SysUserService;
import com.starless.filemanagerbackend.utils.FileTypeDetector;
import com.starless.filemanagerbackend.utils.RedisCache;
import com.starless.filemanagerbackend.utils.updateRedis.UpdateUserDataToRedis;
import jakarta.annotation.Resource;
import org.jsoup.internal.StringUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Objects;
import java.util.UUID;


/**
 * 用户表(SysUser)表服务实现类
 *
 * @author StarLess
 * @since 2025-08-25 14:25:47
 */
@Service
public class SysUserServiceImpl implements SysUserService {

    @Resource
    private RedisCache redisCache;

    @Resource
    private SysMenuDao sysMenuDao;

    @Resource
    private SysRoleDao sysRoleDao;

    @Resource
    private SysUserDao sysUserDao;

    @Resource
    private UpdateUserDataToRedis updateUserDataToRedis;

    //文件上传的路径
    @Value("${file.upload_avatar_path}")
    private String uploadAvatarPath;

    @Override
    public RestBean<?> getUserDetail(String redisuserId) {
        //从redis中获取用户信息
        LoginUser loginUser = redisCache.getCacheObject("login:"+redisuserId);
//        System.out.println(loginUser);
        //自己特别封装
        JSONObject js = new JSONObject();
        js.put("nickName", loginUser.getUser().getNickName());
        js.put("phonenumber", loginUser.getUser().getPhonenumber());
        js.put("sex", loginUser.getUser().getSex());
        js.put("avatar", loginUser.getUser().getAvatar());
        js.put("email", loginUser.getUser().getEmail());
        //权限列表

        js.put("permissions", sysMenuDao.selectMenuNameTreeByUserId(Long.valueOf(redisuserId)));
        String roleName=sysRoleDao.selectRoleNameById(Long.valueOf(redisuserId));
        if(StringUtil.isBlank(roleName)){
            roleName="普通用户";
        }
        js.put("roleName",roleName);
        return RestBean.success(js);
    }


    //用户头像上传接口
    @Override
    public RestBean<?> addAvatar(MultipartFile file, String userid) throws Exception {
        //判一下文件
        // 设置上传至项目文件夹下的uploadFile文件夹中，没有文件夹则创建

        File dir = new File(uploadAvatarPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        //读取文件名
        String fileName = file.getOriginalFilename();
        //文件名不能为空
        if(!StringUtils.hasText(fileName)){
            return RestBean.error("文件名不能为空");
        }
        String filetype= FileTypeDetector.getFileType(fileName);
        if(!filetype.equals("1")){
            return RestBean.error("请上传图片格式的文件");
        }
        //文件名以点切割
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        //生成文件相关的uuid以此为文件名
        String filepath_name= new StringBuilder().append(UUID.randomUUID().toString().replaceAll("-", "")).append("AVATAR.").append(extension).toString();


        //更新用户头像路径到数据库(直接拿uuid名字显示)
        String AvatarIsExist = sysUserDao.getAvatarById(Long.valueOf(userid));
        if(AvatarIsExist.equals("avatar.jpg")){
            if(sysUserDao.updateAvatarById(filepath_name, Long.valueOf(userid))>0){
                //文件写入
                file.transferTo(new File(dir.getAbsolutePath()+File.separator  + filepath_name));
                updateUserDataToRedis.updateUserData(userid);
                return RestBean.success("头像上传成功",filepath_name);}
            else{return RestBean.error("头像上传失败");}


        }else{
            //删除旧头像
            File folder = new File(uploadAvatarPath,AvatarIsExist);
            //查找文件是否存在
            if (!folder.exists()) {
                return RestBean.error("头像操作失败,旧头像文件不存在");
            }

            //删除文件
            if (folder.delete()) {
                //更新数据库记录为新头像
                int i = sysUserDao.updateAvatarById(filepath_name, Long.valueOf(userid));
                if(i>0){
                    //文件写入
                    file.transferTo(new File(dir.getAbsolutePath()+File.separator  + filepath_name));
                    //顺便实现一下redis的用户信息更新
                    updateUserDataToRedis.updateUserData(userid);
                    return RestBean.success("头像更新成功",filepath_name);
                }else {
                    return RestBean.error("头像更新失败");
                }
            } else {
                return RestBean.error("头像更新失败");
            }
        }




    }

    @Override
    public RestBean<?> updateUser(UserEditRq userEdit, String userid) {
        //判断邮箱是否重复
        LambdaQueryWrapper <SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysUser::getEmail,userEdit.getEmail());
        SysUser sysUser = sysUserDao.selectOne(queryWrapper);
        if(sysUser!=null && !Objects.equals(sysUser.getId(), Long.valueOf(userid))){
            return RestBean.error("该邮箱已被绑定,用户信息更新失败");
        }
        //获取当前用户信息,判断邮箱是否已经存在(如果存在则不让他修改邮箱,邮箱只用来找回密码)
        LambdaQueryWrapper<SysUser> wp=new LambdaQueryWrapper<>();
        wp.eq(SysUser::getId,Long.valueOf(userid));
        SysUser currentUser = sysUserDao.selectOne(wp);
        if(currentUser==null){
            return RestBean.error("用户不存在,用户信息更新失败");
        }else if (!StringUtil.isBlank(currentUser.getEmail())){
            if(!currentUser.getEmail().equals(userEdit.getEmail())){
                return RestBean.error("邮箱已绑定,不允许修改邮箱,用户信息更新失败");
            }
        }
        //----------------

        int us= sysUserDao.updateUserDataById(userEdit.getNickName(),userEdit.getPhone(),userEdit.getSex(),userEdit.getEmail(),Long.valueOf(userid));
        if(us>0){
            //顺便实现一下redis的用户信息更新
            updateUserDataToRedis.updateUserData(userid);
            return RestBean.success("用户信息更新成功",null);
        }else {
            return RestBean.error("用户信息更新失败");
        }

    }
}
