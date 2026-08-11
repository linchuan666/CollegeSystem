package com.junjie.filter;


import com.junjie.config.JwtConfig;
import com.junjie.util.JwtUtil;
import io.jsonwebtoken.JwtException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.stream.Collectors;

/**
 * JWT认证过滤器
 * <p>
 * 该过滤器是JWT无状态认证的核心组件，继承自OncePerRequestFilter（保证每个请求只执行一次）。
 * 它会在Spring Security的UsernamePasswordAuthenticationFilter之前执行，
 * 负责拦截所有HTTP请求，从请求头中提取JWT Token并进行解析验证，
 * 验证通过后将用户认证信息设置到Spring Security的SecurityContext中，
 * 使后续的过滤器和Controller能够通过SecurityContextHolder获取当前登录用户。
 * </p>
 * <p>
 * 执行流程：
 * 1. 从请求头Authorization中提取JWT Token
 * 2. 解析Token获取用户名
 * 3. 通过UserDetailsService加载用户完整信息（含角色权限）
 * 4. 验证Token有效性（用户名匹配、未过期）
 * 5. 构建UsernamePasswordAuthenticationToken并设置到SecurityContext
 * </p>
 *
 * @author example
 */
@Slf4j
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    /**
     * JWT配置类，包含请求头名称、Token前缀等配置信息
     */
    @Resource
    private JwtConfig jwtConfig;

    /**
     * JWT工具类，提供Token生成、解析、验证等方法
     */
    @Resource
    private JwtUtil jwtUtil;

    /**
     * 用户详情服务，用于根据用户名从数据库加载用户的完整信息（含角色权限）
     */
    @Resource
    private UserDetailsService userDetailsService;

    /**
     * 过滤器核心方法：处理每个HTTP请求的JWT认证逻辑
     * <p>
     * 详细处理步骤：
     * 1. 记录请求URI和方法，便于日志追踪
     * 2. 从请求头中提取JWT Token，如果没有Token则直接放行（由后续过滤器判断是否需要认证）
     * 3. 有Token的情况下：
     *    a. 解析Token，获取其中存储的用户名（Subject）
     *    b. 如果SecurityContext中尚无认证信息（避免重复认证），则加载用户详情
     *    c. 验证Token是否有效（用户名一致、未过期）
     *    d. 验证通过后，构建认证令牌并存入SecurityContext，供后续使用
     * 4. 无论认证成功与否，都继续执行后续过滤器链（认证失败由认证入口处理）
     * 5. 记录响应状态码
     * </p>
     *
     * @param request      当前HTTP请求对象，用于获取请求头和请求参数
     * @param response     当前HTTP响应对象
     * @param filterChain  过滤器链，用于将请求传递给下一个过滤器
     * @throws ServletException Servlet异常
     * @throws IOException      IO异常
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // 记录请求路径和HTTP方法，方便调试和问题追踪
        String requestURI = request.getRequestURI();
        String method = request.getMethod();
        log.info("处理请求: {} {}", method, requestURI);
        
        // 从请求头中提取JWT Token
        String token = getTokenFromRequest(request);

        if (StringUtils.hasText(token)) {
            // Token存在，打印前10位便于定位（不打印完整Token避免泄露）
            log.info("找到令牌: {}", token.substring(0, Math.min(10, token.length())) + "...");
            try {
                // 步骤1：从JWT Token中解析出用户名（即JWT的subject字段）
                String username = jwtUtil.getUsernameFromToken(token);
                log.info("从令牌中提取用户名: {}", username);

                // 步骤2：判断用户名是否有效，且当前SecurityContext中是否已有认证信息
                // 如果已有认证信息则跳过，避免重复查询数据库
                if (StringUtils.hasText(username) && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // 步骤3：通过UserDetailsService从数据库加载用户的完整信息（含角色、权限）
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    
                    // 将用户的权限列表拼接为字符串，用于日志输出
                    String authorities = userDetails.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.joining(", "));
                    log.info("加载用户详情: {}, 权限: {}", username, authorities);

                    // 步骤4：验证JWT Token的有效性
                    // 验证规则：Token中的用户名与userDetails一致，且Token未过期
                    if (jwtUtil.validateToken(token, userDetails)) {
                        // 步骤5：构建Spring Security的认证令牌（已认证状态）
                        // 参数：主体(用户信息)、密码(null，因为已认证过)、权限列表
                        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.getAuthorities());
                        // 将请求详情（IP地址、SessionID等）存入认证令牌，便于后续审计
                        authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                        // 步骤6：将认证令牌设置到SecurityContext（线程级别的安全上下文）
                        // 后续的过滤器、Controller、Service都可以通过SecurityContextHolder获取认证信息
                        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                        log.info("用户 {} 认证成功，权限: {}", username, authorities);
                        
                        // 特殊逻辑：访问仪表盘路径时额外检查并记录用户权限情况（调试用）
                        if (requestURI.startsWith("/dashboard")) {
                            boolean hasDashboardAccess = userDetails.getAuthorities().stream()
                                .anyMatch(auth -> {
                                    String authority = auth.getAuthority();
                                    return authority.equals("admin") || 
                                           authority.equals("teacher") || 
                                           authority.equals("student");
                                });
                            log.info("用户 {} 访问仪表盘: {}, 是否有权限: {}", username, requestURI, hasDashboardAccess);
                        }
                    } else {
                        // Token验证失败（用户名不匹配或Token已过期）
                        log.warn("令牌验证失败: {}", token.substring(0, Math.min(10, token.length())) + "...");
                    }
                }
            } catch (JwtException e) {
                // JWT解析过程中出现异常（格式错误、签名无效、Token被篡改等）
                log.error("JWT验证失败: {}", e.getMessage());
            }
        } else {
            // 请求头中没有携带Token，记录警告日志，由后续的认证入口判断是否需要登录
            log.warn("请求未包含令牌: {} {}", method, requestURI);
        }

        // 无论认证成功与否，都继续调用后续过滤器
        // 认证失败的请求，如果访问的是需要认证的接口，会被后续的AuthenticationEntryPoint拦截返回401
        filterChain.doFilter(request, response);
        
        // 请求处理完成后记录响应状态码，便于统计分析
        log.info("请求完成: {} {} 状态码: {}", method, requestURI, response.getStatus());
    }

    /**
     * 从HTTP请求头中提取JWT Token
     * <p>
     * JWT Token的标准传输格式是放在请求头Authorization中，格式为：
     * Authorization: Bearer {token}
     * 该方法会读取配置的请求头名称（通常是"Authorization"）和前缀（通常是"Bearer"），
     * 截取前缀后面的部分作为真正的Token字符串返回。
     * </p>
     *
     * @param request HTTP请求对象
     * @return String 提取出的Token字符串，请求头不存在或格式不对时返回null
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        // 从请求头中读取配置的JWT头字段值（如"Authorization"）
        String bearerToken = request.getHeader(jwtConfig.getHeader());
        // 判断值是否存在，且以配置的前缀+空格开头（如"Bearer "）
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(jwtConfig.getTokenPrefix() + " ")) {
            // 截取前缀+空格后面的部分，即为真正的JWT Token
            return bearerToken.substring(jwtConfig.getTokenPrefix().length() + 1);
        }
        return null;
    }
} 