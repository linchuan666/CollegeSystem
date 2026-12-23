package com.junjie.controller.School;



import com.junjie.domain.vo.resp.LoginResponseVo;
import com.junjie.dto.LoginDTO;
import com.junjie.service.LoginService;
import com.junjie.util.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * 登录认证控制器
 * <p>
 * 该控制器提供用户认证相关的接口，主要功能包括：
 * 1. 用户登录：验证用户名和密码，生成并返回JWT Token
 * 2. 用户登出：清除当前用户的登录状态
 * </p>
 * <p>
 * 接口路径前缀：/auth
 * 该路径下的接口在SecurityConfig中配置为允许匿名访问，无需登录即可调用
 * </p>
 *
 * @author example
 */
@RequestMapping("/auth")
@Tag(name = "登录管理", description = "登录相关接口")
@RestController
public class LoginController {

    /**
     * 登录业务服务，处理登录、登出等核心认证逻辑
     */
    @Resource
    private LoginService loginService;

    /**
     * 用户登录接口
     * <p>
     * 接收用户提交的登录信息（用户名、密码），进行身份认证：
     * 1. Spring Security通过AuthenticationManager验证用户名密码
     * 2. 认证成功后生成JWT Token
     * 3. 将用户信息和Token封装后返回给前端
     * </p>
     *
     * @param loginDTO 登录请求体，包含用户名(username)和密码(password)
     *                 使用@Valid注解启用参数校验，确保用户名和密码不为空
     * @return Result<LoginResponseVo> 统一响应结果，包含：
     *         - 成功时返回登录成功消息和用户信息+Token
     *         - 失败时由全局异常处理器返回错误信息
     */
    @Operation(summary = "用户登录", description = "用户登录接口")
    @PostMapping("/login")
    public Result<LoginResponseVo> login(@Valid @RequestBody LoginDTO loginDTO) {
        // 调用登录服务进行认证并获取登录响应
        LoginResponseVo loginResponse = loginService.login(loginDTO);
        // 封装成功响应返回给前端
        return Result.success("登录成功", loginResponse);
    }

    /**
     * 用户登出接口
     * <p>
     * 清除当前用户的登录状态。
     * 在JWT无状态认证模式下，登出操作通常包括：
     * 1. 清除SecurityContext中的认证信息
     * 2. （可选）将Token加入黑名单，防止再次使用
     * </p>
     *
     * @return Result<Void> 统一响应结果，返回登出成功消息
     */
    @Operation(summary = "用户登出", description = "用户登出接口")
    @PostMapping("/logout")
    public Result<Void> logout() {
        // 调用登出服务清除登录状态
        loginService.logout();
        // 返回登出成功响应
        return Result.success("登出成功");
    }
    
} 