package com.junjie.config;


import com.junjie.common.config.AccessDeniedHandlerImpl;
import com.junjie.common.config.AuthenticationEntryPointImpl;
import com.junjie.filter.JwtAuthenticationFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.access.AccessDeniedHandlerImpl;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


import javax.annotation.Resource;

/**
 * Spring Security核心配置类
 * <p>
 * 该配置类负责整个应用的安全策略配置，主要包括：
 * 1. 密码加密方式的配置（使用BCrypt算法）
 * 2. 认证管理器的创建与配置
 * 3. 安全过滤器链的配置，包括：
 *    - CSRF防护的关闭（因为使用JWT无状态认证）
 *    - Session管理策略设置为无状态（STATELESS）
 *    - 请求授权规则的配置（哪些路径可以匿名访问，哪些需要认证）
 *    - JWT认证过滤器的添加
 *    - 认证失败和授权失败的异常处理
 * </p>
 *
 * @author example
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@Slf4j
public class SecurityConfig {

    /**
     * JWT认证过滤器，用于在请求到达前验证Token有效性
     */
    @Resource
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * 用户详情服务，用于从数据库加载用户信息进行认证
     */
    @Resource
    private UserDetailsService userDetailsService;

    /**
     * 认证失败处理器，当用户未登录或Token无效时触发
     */
    @Resource
    private AuthenticationEntryPointImpl authenticationEntryPoint;

    /**
     * 授权失败处理器，当用户已登录但无权限访问资源时触发
     */
    @Resource
    private AccessDeniedHandlerImpl accessDeniedHandler;

    /**
     * 配置密码编码器
     * <p>
     * 使用Spring Security提供的BCryptPasswordEncoder实现密码加密。
     * BCrypt是一种单向哈希加密算法，具有以下特点：
     * 1. 自带盐值（salt），每次加密结果不同
     * 2. 计算强度可调节，有效防止暴力破解
     * 3. 是Spring Security官方推荐的密码加密方式
     * </p>
     *
     * @return BCryptPasswordEncoder 密码编码器实例
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 配置认证管理器
     * <p>
     * 认证管理器是Spring Security认证流程的核心入口，负责处理认证请求。
     * 本方法通过以下步骤创建认证管理器：
     * 1. 创建DaoAuthenticationProvider（基于数据库的认证提供者）
     * 2. 设置UserDetailsService，用于从数据库加载用户信息
     * 3. 设置PasswordEncoder，用于密码比对时的加密处理
     * 4. 将认证提供者包装为ProviderManager并返回
     * </p>
     *
     * @return AuthenticationManager 认证管理器实例
     */
    @Bean
    public AuthenticationManager authenticationManager() {
        log.info("创建认证管理器，使用UserDetailsService: {}", userDetailsService.getClass().getName());
        // 创建基于数据库的认证提供者
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        // 设置用户详情服务，用于加载用户信息
        provider.setUserDetailsService(userDetailsService);
        // 设置密码编码器，用于密码的加密和比对
        provider.setPasswordEncoder(passwordEncoder());
        // 创建并返回认证管理器
        return new ProviderManager(provider);
    }

    /**
     * 配置安全过滤器链（核心安全配置）
     * <p>
     * 该方法定义了整个应用的HTTP安全策略，主要配置项包括：
     * 1. 禁用CSRF防护：由于使用JWT进行无状态认证，不需要CSRF保护
     * 2. Session管理：设置为STATELESS（无状态），不创建也不使用HttpSession
     * 3. 请求授权规则：
     *    - 允许所有OPTIONS请求（用于CORS跨域预检）
     *    - 允许匿名访问静态资源（首页、favicon、static目录、uploads目录）
     *    - 允许匿名访问Swagger/Knife4j接口文档相关资源
     *    - 允许匿名访问登录、登出等认证相关接口
     *    - 其他所有请求必须经过认证
     * 4. 添加JWT认证过滤器：在UsernamePasswordAuthenticationFilter之前执行
     * 5. 异常处理：配置认证失败和授权失败的自定义处理器
     * </p>
     *
     * @param http HttpSecurity构建器，用于配置安全策略
     * @return SecurityFilterChain 构建完成的安全过滤器链
     * @throws Exception 配置过程中可能抛出的异常
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                // 禁用CSRF（跨站请求伪造）防护，JWT认证天然防护CSRF
                .csrf(AbstractHttpConfigurer::disable)
                // 配置Session管理策略为无状态，不创建Session，完全依赖JWT
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 配置请求授权规则
                .authorizeHttpRequests(auth -> auth
                        // 允许所有 OPTIONS 请求通过（用于CORS跨域预检请求）
                        .requestMatchers(new AntPathRequestMatcher("/**", HttpMethod.OPTIONS.name())).permitAll()

                        // 允许匿名访问的静态资源路径：首页、favicon图标
                        .requestMatchers(
                                new AntPathRequestMatcher("/"),
                                new AntPathRequestMatcher("/index.html"),
                                new AntPathRequestMatcher("/favicon.ico"),
                                new AntPathRequestMatcher("/api/favicon.ico")
                        ).permitAll()

                        // 允许匿名访问的静态资源目录：静态文件、上传文件
                        .requestMatchers(
                                new AntPathRequestMatcher("/static/**"),
                                new AntPathRequestMatcher("/uploads/**"),
                                new AntPathRequestMatcher("/api/uploads/**")
                        ).permitAll()

                        // 允许匿名访问Swagger/Knife4j接口文档相关资源
                        .requestMatchers(
                                new AntPathRequestMatcher("/swagger-ui.html"),
                                new AntPathRequestMatcher("/swagger-ui/**"),
                                new AntPathRequestMatcher("/doc.html"),
                                new AntPathRequestMatcher("/api/doc.html"),
                                new AntPathRequestMatcher("/v3/api-docs/**"),
                                new AntPathRequestMatcher("/v3/api-docs/swagger-config"),
                                new AntPathRequestMatcher("/swagger-resources/**"),
                                new AntPathRequestMatcher("/webjars/**"),
                                new AntPathRequestMatcher("/api-docs/**"),
                                new AntPathRequestMatcher("/configuration/ui"),
                                new AntPathRequestMatcher("/configuration/security")
                        ).permitAll()

                        // 允许匿名访问的认证相关接口：登录、获取用户信息、登出
                        .requestMatchers(
                                new AntPathRequestMatcher("/login"),
                                new AntPathRequestMatcher("/api/login"),
                                new AntPathRequestMatcher("/auth/login"),
                                new AntPathRequestMatcher("/auth/user/info"),
                                new AntPathRequestMatcher("/auth/logout")
                        ).permitAll()

                        // 除以上配置的路径外，其他所有请求都需要经过认证才能访问
                        .anyRequest().authenticated()
                )
                // 在UsernamePasswordAuthenticationFilter之前添加JWT认证过滤器
                // 该过滤器会从请求头中提取JWT Token，解析并设置认证信息到SecurityContext
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                // 配置异常处理
                .exceptionHandling(ex -> ex
                        // 认证失败处理器：未登录、Token无效或过期时返回401
                        .authenticationEntryPoint(authenticationEntryPoint)
                        // 授权失败处理器：已登录但无权限时返回403
                        .accessDeniedHandler(accessDeniedHandler)
                )
                // 构建并返回安全过滤器链
                .build();
    }
}