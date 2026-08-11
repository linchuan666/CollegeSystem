package com.junjie.controller.School;



import com.junjie.dto.LoginDTO;
import com.junjie.dto.LoginResponseDTO;
import com.junjie.service.LoginService;
import com.junjie.util.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import java.util.List;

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
     * @return Result<LoginResponseDTO> 统一响应结果，包含：
     *         - 成功时返回登录成功消息和用户信息+Token
     *         - 失败时由全局异常处理器返回错误信息
     */
    @Operation(summary = "用户登录", description = "用户登录接口")
    @PostMapping("/login")
    public Result<LoginResponseDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        // 调用登录服务进行认证并获取登录响应
        LoginResponseDTO loginResponse = loginService.login(loginDTO);
        // 封装成功响应返回给前端
        return Result.success("登录成功", loginResponse);
    }

    /**
     * 获取当前登录用户信息（预留接口，暂未启用）
     * <p>
     * 根据当前登录用户的Token解析用户身份，返回完整的用户信息。
     * 可用于前端刷新页面后恢复用户登录状态。
     * </p>
     *
     * @return Result<LoginResponseDTO> 当前登录用户的详细信息
     */
//    @Operation(summary = "获取当前登录用户信息", description = "获取当前登录用户信息接口")
//    @GetMapping("/user/info")
//    public Result<LoginResponseDTO> getUserInfo() {
//        LoginResponseDTO userInfo = loginService.getUserInfo();
//        return Result.success(userInfo);
//    }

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
    
    /**
     * 获取用户路由菜单（预留接口，暂未启用）
     * <p>
     * 根据当前登录用户的角色权限，返回该用户可以访问的前端路由菜单列表。
     * 用于实现基于角色的动态菜单显示。
     * </p>
     *
     * @return Result<List<SysMenu>> 用户可访问的菜单列表
     */
//    @Operation(summary = "获取用户路由菜单", description = "获取当前用户可访问的路由菜单")
//    @GetMapping("/routes")
//    public Result<List<SysMenu>> getRoutes() {
//        List<SysMenu> menuList = loginService.getUserMenuList();
//        return Result.success(menuList);
//    }
} 