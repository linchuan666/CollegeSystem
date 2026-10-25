package com.junjie.util;

import com.junjie.domain.po.SysUser;
import com.junjie.security.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Spring Security 工具类
 * <p>
 * 提供获取当前登录用户信息的便捷方法，避免在每个 Controller 中重复编写
 * SecurityContextHolder.getContext().getAuthentication().getPrincipal() 的样板代码。
 * </p>
 */
public class SecurityUtils {

    /**
     * 获取当前登录用户的 LoginUser 对象
     *
     * @return LoginUser 当前登录用户，未登录时返回 null
     */
    public static LoginUser getLoginUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return null;
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof LoginUser) {
            return (LoginUser) principal;
        }
        return null;
    }

    /**
     * 获取当前登录用户的 SysUser 信息
     *
     * @return SysUser 当前登录用户实体，未登录时返回 null
     */
    public static SysUser getCurrentUser() {
        LoginUser loginUser = getLoginUser();
        return loginUser != null ? loginUser.getUser() : null;
    }

    /**
     * 获取当前登录用户的ID（sys_user.id）
     *
     * @return Long 用户ID，未登录时返回 null
     */
    public static Long getCurrentUserId() {
        SysUser user = getCurrentUser();
        return user != null ? user.getId() : null;
    }

    /**
     * 判断当前登录用户是否拥有指定角色
     *
     * @param role 角色标识，如 "admin"、"teacher"、"student"
     * @return true-拥有该角色 false-不拥有或未登录
     */
    public static boolean hasRole(String role) {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null || loginUser.getRoles() == null) {
            return false;
        }
        return loginUser.getRoles().contains(role);
    }
}
