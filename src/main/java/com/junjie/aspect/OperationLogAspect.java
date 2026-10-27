package com.junjie.aspect;

import com.junjie.aspect.annotation.OperationLog;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * 操作日志切面
 * 自动拦截Controller层方法，记录操作日志
 */
@Slf4j
@Aspect
@Component
public class OperationLogAspect {

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    // ==================== 切点定义 ====================

    /**
     * 切点1：匹配所有Controller层方法
     */
    @Pointcut("execution(* com.junjie.controller..*.*(..))")
    public void controllerPointcut() {}

    /**
     * 切点2：匹配带 @OperationLog 注解的方法
     */
    @Pointcut("@annotation(com.junjie.aspect.annotation.OperationLog)")
    public void annotationPointcut() {}

    // ==================== 通知实现 ====================

    /**
     * 前置通知：方法执行前记录请求信息
     */
    @Before("controllerPointcut()")
    public void beforeAdvice() {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            log.debug("【前置】请求URL: {}, 方法: {}",
                    request.getRequestURL(), request.getMethod());

        }
    }

    /**
     * 后置通知：方法执行后记录完成
     */
    @After("controllerPointcut()")
    public void afterAdvice() {
        log.debug("【后置】请求处理完成 - {}", LocalDateTime.now());
    }

    /**
     * 环绕通知：带 @OperationLog 注解的方法，记录完整操作日志
     */
    @Around("annotationPointcut()")
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        // 获取方法信息
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        OperationLog operationLog = method.getAnnotation(OperationLog.class);

        // 获取请求信息
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

        // 构建日志
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("\n========== 操作日志 ==========\n");
        logBuilder.append("操作描述: ").append(operationLog.value()).append("\n");
        logBuilder.append("请求时间: ").append(LocalDateTime.now()).append("\n");
        logBuilder.append("请求方式: ").append(request.getMethod()).append("\n");
        logBuilder.append("请求URL: ").append(request.getRequestURL()).append("\n");

        // 记录请求参数
        if (operationLog.saveParams()) {
            Object[] args = joinPoint.getArgs();
            String paramsJson = objectMapper.writeValueAsString(args);
            logBuilder.append("请求参数: ").append(paramsJson).append("\n");
        }

        try {
            // 执行原方法
            Object result = joinPoint.proceed();

            // 记录执行结果
            long costTime = System.currentTimeMillis() - startTime;
            logBuilder.append("执行状态: 成功\n");
            logBuilder.append("耗时: ").append(costTime).append("ms\n");
            logBuilder.append("返回结果: ").append(objectMapper.writeValueAsString(result)).append("\n");

            log.info(logBuilder.toString());
            return result;

        } catch (Throwable ex) {
            // 记录异常
            long costTime = System.currentTimeMillis() - startTime;
            logBuilder.append("执行状态: 失败\n");
            logBuilder.append("耗时: ").append(costTime).append("ms\n");
            logBuilder.append("异常信息: ").append(ex.getMessage()).append("\n");

            log.error(logBuilder.toString());
            throw ex;
        }
    }
}