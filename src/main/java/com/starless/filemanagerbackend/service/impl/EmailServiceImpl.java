package com.starless.filemanagerbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.starless.filemanagerbackend.dao.SysUserDao;
import com.starless.filemanagerbackend.entity.SysUser;
import com.starless.filemanagerbackend.entity.request.ResetPwdRq;
import com.starless.filemanagerbackend.entity.request.SendCodeRq;
import com.starless.filemanagerbackend.entity.response.RestBean;
import com.starless.filemanagerbackend.service.EmailService;
import com.starless.filemanagerbackend.utils.RedisCache;
import jakarta.annotation.Resource;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.jsoup.internal.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class EmailServiceImpl implements EmailService {

    private static final String CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final SecureRandom RAND = new SecureRandom();

    @Resource
    private JavaMailSender sender;

    @Resource
    private RedisCache redisCache;

    @Resource
    private SysUserDao sysUserDao;


    @Value("${spring.mail.username}")
    private String sendEmailName;

    @Override
    public RestBean<?> sendCodeEmail(SendCodeRq sendCodeRq) throws IOException, MessagingException {

        if(StringUtil.isBlank(sendCodeRq.getEmail())){
            return RestBean.error("邮箱不能为空");
        }
        if(StringUtil.isBlank(sendCodeRq.getCheck_code())){
            return RestBean.error("非法操作,IP已被记录");
        }
        //判断数据库中是否有该邮箱
        LambdaQueryWrapper<SysUser> wrapper=new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getEmail,sendCodeRq.getEmail());
        SysUser user = sysUserDao.selectOne(wrapper);
        if(user==null){
            return RestBean.error("该邮箱未注册/该账户已被封禁");
        }


        //生成验证码
        String The_Code = RAND.ints(6, 0, CHARS.length())
                .mapToObj(CHARS::charAt)
                .map(String::valueOf)
                .collect(Collectors.joining());
        //获取email模板
        String html = new String(
                new ClassPathResource("templates/template.html").getInputStream()
                        .readAllBytes(),
                StandardCharsets.UTF_8
        );
        html = html.replace("{{code}}", The_Code);
        //正常邮件发送
        MimeMessage message = sender.createMimeMessage();;
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        //设置邮件标题
        helper.setSubject("文件管理系统");
        //设置邮件内容
        helper.setText(html,true);
        //设置邮件发送给谁，可以多个，这里就发给你的QQ邮箱
        helper.setTo(sendCodeRq.getEmail());
        //邮件发送者，这里要与配置文件中的保持一致
        helper.setFrom(sendEmailName);
        //OK，万事俱备只欠发送
        sender.send(message);
        redisCache.setCacheObject("EmailCode:"+sendCodeRq.getEmail(),The_Code,5, TimeUnit.MINUTES);
        return RestBean.success("验证码发送成功，请注意查收",null);
    }

    @Override
    public RestBean<?> resetPwd(ResetPwdRq resetPwdRq) {
        //判断邮箱是否存在
        LambdaQueryWrapper<SysUser> wrapper=new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getEmail,resetPwdRq.getEmail());
        SysUser user = sysUserDao.selectOne(wrapper);
        if(user==null){
            return RestBean.error("该邮箱未注册/该账户已被封禁");
        }
        //从Redis中获取验证码
        String code = redisCache.getCacheObject("EmailCode:" + resetPwdRq.getEmail());
        if(StringUtil.isBlank(code)){
            return RestBean.error("验证码错误或已过期");
        }
        if(Objects.equals(code, resetPwdRq.getCode())){
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String encodedPassword = encoder.encode(resetPwdRq.getNewPassword());
            int i = sysUserDao.resetPassword(encodedPassword, resetPwdRq.getEmail());
            if(i>0){
                redisCache.deleteObject("EmailCode:" + resetPwdRq.getEmail());
                return RestBean.success("密码重置成功",null);
            }else {
                return RestBean.error("密码重置失败，请稍后重试");
            }
            //实现重置密码
        }

        return RestBean.error("验证码错误或已过期");
    }
}
