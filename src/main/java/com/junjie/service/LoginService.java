package com.junjie.service;


import com.junjie.dto.LoginDTO;
import com.junjie.dto.LoginResponseDTO;

import java.util.List;

/**
 * 登录认证服务接口
 * <p>
 * 该接口定义了用户认证相关的核心业务操作，包括：
 * 1. 用户登录：验证身份并生成Token
 * 2. 用户登出：清除登录状态
 * 3. 获取用户信息：查询当前登录用户的详细信息（预留）
 * 4. 获取用户菜单：查询当前用户可访问的菜单列表（预留）
 * </p>
 *
 * @author example
 */
public interface LoginService {

    /**
     * 用户登录方法
     * <p>
     * 接收用户提交的登录信息，执行以下流程：
     * 1. 通过Spring Security的AuthenticationManager进行身份认证
     * 2. 认证成功后加载用户详细信息
     * 3. 根据用户信息生成JWT Token
     * 4. 将用户信息和Token封装后返回
     * </p>
     *
     * @param loginDTO 登录请求数据传输对象，包含用户名和密码
     * @return LoginResponseDTO 登录响应数据传输对象，包含用户ID、用户名、真实姓名、Token等信息
     */
    LoginResponseDTO login(LoginDTO loginDTO);

    /**
     * 获取当前登录用户信息（预留方法，暂未启用）
     * <p>
     * 从SecurityContext中获取当前登录用户的身份信息，查询数据库返回用户的完整信息。
     * 可用于前端页面刷新后恢复用户登录状态。
     * </p>
     *
     * @return LoginResponseDTO 当前登录用户的详细信息，包含角色、权限等
     */
//    LoginResponseDTO getUserInfo();

    /**
     * 用户登出方法
     * <p>
     * 清除当前用户的登录认证信息，主要操作：
     * 1. 清除SecurityContextHolder中存储的认证信息
     * 2. （可选）将当前Token加入黑名单防止再次使用
     * </p>
     */
    void logout();
    
    /**
     * 获取当前用户菜单列表（预留方法，暂未启用）
     * <p>
     * 根据当前登录用户的角色和权限，从数据库查询该用户可以访问的前端路由菜单树，
     * 用于前端动态渲染侧边栏菜单。
     * </p>
     *
     * @return List<SysMenu> 菜单树列表，包含菜单层级结构
     */
   // List<SysMenu> getUserMenuList();
} 