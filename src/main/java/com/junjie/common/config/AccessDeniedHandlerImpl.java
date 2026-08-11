package com.junjie.common.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.junjie.util.Result;
import com.junjie.util.ResultCode;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 授权失败处理器（403 Forbidden）
 * <p>
 * 该类实现了Spring Security的AccessDeniedHandler接口，用于处理用户授权失败的情况。
 * 触发场景：当用户已经通过认证（已登录），但没有权限访问请求的资源时，
 * Spring Security会调用此处理器返回自定义的错误响应。
 * </p>
 * <p>
 * 返回内容：
 * - HTTP状态码：403 Forbidden
 * - Content-Type：application/json;charset=UTF-8
 * - 响应体：统一的Result格式，包含FORBIDDEN对应的错误码和错误信息
 * </p>
 *
 * @author example
 */
@Component
public class AccessDeniedHandlerImpl implements AccessDeniedHandler {

    /**
     * Jackson的ObjectMapper对象，用于将Java对象序列化为JSON字符串
     */
    @Resource
    private ObjectMapper objectMapper;

    /**
     * 处理授权失败的请求
     * <p>
     * 当用户已登录但权限不足时，该方法会被Spring Security调用。
     * 处理流程：
     * 1. 设置HTTP响应状态码为403（SC_FORBIDDEN）
     * 2. 设置响应内容类型为JSON格式，编码为UTF-8
     * 3. 将封装好的错误Result对象序列化为JSON字符串并写入响应
     * </p>
     *
     * @param request               当前的HTTP请求对象
     * @param response              当前的HTTP响应对象，用于向客户端返回数据
     * @param accessDeniedException 授权失败时抛出的异常对象，包含具体的失败原因
     * @throws IOException      写入响应流时可能抛出的IO异常
     * @throws ServletException Servlet处理过程中可能抛出的Servlet异常
     */
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        // 设置响应状态码为403 Forbidden，表示服务器理解请求但拒绝授权
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        // 设置响应内容类型为JSON格式，字符编码为UTF-8
        response.setContentType("application/json;charset=UTF-8");
        // 使用ObjectMapper将Result对象序列化为JSON字符串并写入响应输出流
        response.getWriter().write(objectMapper.writeValueAsString(Result.error(ResultCode.FORBIDDEN)));
    }
} 