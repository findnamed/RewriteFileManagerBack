package com.starless.filemanagerbackend.aop;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.starless.filemanagerbackend.annotation.OperationLog;
import com.starless.filemanagerbackend.utils.Log;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggerAspect {


    /** 拦截所有带 @OperationLog 的方法 */
    @Around("@annotation(log)")
    public Object around(ProceedingJoinPoint joinPoint, OperationLog log) throws Throwable {
        //判断level 决定日志级别
        //获取当前时间戳
        long start = System.currentTimeMillis();
        //拿到类名
        String className = joinPoint.getTarget().getClass().getSimpleName();
        //拿到方法名
        String methodName = joinPoint.getSignature().getName();
        //拿到注解上的操作名称
        String action_name = log.action();

        LogLevel(log.level(), "入参",action_name,className,methodName,joinPoint,start,null);
        Object result;
        try {
            // 2. 执行原方法
            result = joinPoint.proceed();
        } catch (Throwable ex) {
            // 3. 异常也记录
            Log.ERROR("<<< [{}] {}.{} | 异常: {} | 耗时: {}ms",
                    action_name, className, methodName, ex.toString(),
                    System.currentTimeMillis() - start);
            throw ex;
        }
        LogLevel(log.level(), "出参",action_name,className,methodName,joinPoint,start,result);
        // 4. 正常返回
//        Log.INFO("<<< [{}] {}.{} | 出参: {} | 耗时: {}ms",
//                action_name, className, methodName,
//                result,
//                System.currentTimeMillis() - start);
        return result;
    }


    public void LogLevel(String level,String Direction,String action_name,String className,String methodName,ProceedingJoinPoint joinPoint,long start,Object result) throws JsonProcessingException {

        switch (level) {
            case "WARN":
                if(Direction.equals("入参")) {
                    Log.WARN(">>> [{}] {}.{} | 入参: {}", action_name, className, methodName,
                            joinPoint.getArgs());
                }else{
                    Log.WARN("<<< [{}] {}.{} | 出参: {} | 耗时: {}ms",
                            action_name, className, methodName,
                            result,
                            System.currentTimeMillis() - start);
                }
                break;
            case "ERROR":
                if(Direction.equals("入参")) {
                    Log.ERROR(">>> [{}] {}.{} | 入参: {}", action_name, className, methodName,
                            joinPoint.getArgs());
                }else{
                    Log.ERROR("<<< [{}] {}.{} | 出参: {} | 耗时: {}ms",
                            action_name, className, methodName,
                            result,
                            System.currentTimeMillis() - start);
                }
                break;
            case "USER":
                if(Direction.equals("入参")) {
                    Log.USER(">>> [{}] {}.{} | 入参: {}", action_name, className, methodName,
                            joinPoint.getArgs());
                }else{
                    Log.USER("<<< [{}] {}.{} | 出参: {} | 耗时: {}ms",
                            action_name, className, methodName,
                            result,
                            System.currentTimeMillis() - start);
                }
                break;
            case "INFO":
            default:
                if(Direction.equals("入参")) {
                    Log.INFO(">>> [{}] {}.{} | 入参: {}", action_name, className, methodName,
                            joinPoint.getArgs());
                }else{
                    Log.INFO("<<< [{}] {}.{} | 出参: {} | 耗时: {}ms",
                            action_name, className, methodName,
                            result,
                            System.currentTimeMillis() - start);
                }
        }
    }


}
