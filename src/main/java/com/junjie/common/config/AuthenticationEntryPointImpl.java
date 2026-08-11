package com.junjie.common.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.junjie.util.Result;
//import jakarta.annotation.Resource;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
import com.junjie.util.ResultCode;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 认证失败处理器（401 Unauthorized）
 * <p>
 * 该类实现了Spring Security的AuthenticationEntryPoint接口，用于处理用户认证失败的情况。
 * 触发场景：当用户未登录（未携带Token）或Token无效/过期时，尝试访问需要认证的资源，
 * Spring Security会调用此处理器返回自定义的错误响应。
 * </p>
 * <p>
 * 与AccessDeniedHandlerImpl的区别：
 * - AuthenticationEntryPointImpl：处理未认证（未登录）的情况，返回401
 * - AccessDeniedHandlerImpl：处理已认证但无权限的情况，返回403
 * </p>
 *
 * @author example
 */
@Component
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {

    /**
     * Jackson的ObjectMapper对象，用于将Java对象序列化为JSON字符串
     */
    @Resource
    private ObjectMapper objectMapper;

    /**
     * 处理认证失败的请求
     * <p>
     * 当用户未登录或Token无效时，该方法会被Spring Security调用。
     * 处理流程：
     * 1. 设置HTTP响应状态码为401（SC_UNAUTHORIZED）
     * 2. 设置响应内容类型为JSON格式，编码为UTF-8
     * 3. 将封装好的错误Result对象序列化为JSON字符串并写入响应
     * </p>
     *
     * @param request      当前的HTTP请求对象
     * @param response     当前的HTTP响应对象，用于向客户端返回数据
     * @param authException 认证失败时抛出的异常对象，包含具体的失败原因（如Token过期、签名无效等）
     * @throws IOException      写入响应流时可能抛出的IO异常
     * @throws ServletException Servlet处理过程中可能抛出的Servlet异常
     */
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        // 设置响应状态码为401 Unauthorized，表示需要用户认证
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        // 设置响应内容类型为JSON格式，字符编码为UTF-8
        response.setContentType("application/json;charset=UTF-8");
        // 使用ObjectMapper将Result对象序列化为JSON字符串并写入响应输出流
        response.getWriter().write(objectMapper.writeValueAsString(Result.error(ResultCode.UNAUTHORIZED)));
    }
} 