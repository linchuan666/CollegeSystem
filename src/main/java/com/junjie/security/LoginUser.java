package com.junjie.security;


import com.junjie.domain.po.SysUser;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

/**
 * 登录用户信息实体（实现Spring Security的UserDetails接口）
 * <p>
 * 该类是Spring Security认证体系中的核心用户信息载体，实现了UserDetails接口，
 * 用于封装当前登录用户的完整信息，包括：
 * 1. 系统用户基本信息（SysUser对象，包含用户名、密码、真实姓名等）
 * 2. 用户的权限标识列表（如"system:user:add"）
 * 3. 用户的角色标识列表（如"admin"、"teacher"）
 * </p>
 * <p>
 * UserDetails接口是Spring Security进行身份认证和权限判断的关键对象，
 * 它会被存放在Authentication的Principal中，贯穿整个认证流程。
 * 该对象可通过SecurityContextHolder.getContext().getAuthentication().getPrincipal()获取。
 * </p>
 *
 * @author example
 */
@Data
@NoArgsConstructor
@Slf4j
public class LoginUser implements UserDetails {

    private static final long serialVersionUID = 1L;

    /**
     * 系统用户信息，封装用户的基本属性（用户名、加密密码、真实姓名、手机号、邮箱等）
     */
    private SysUser user;

    /**
     * 用户的权限标识列表，存储格式如["system:user:list", "system:user:add", ...]
     * 用于Spring Security的@PreAuthorize("hasAuthority('xxx')")权限判断
     */
    private List<String> permissions;

    /**
     * 用户的角色标识列表，存储格式如["admin", "teacher", ...]
     * 用于Spring Security的@PreAuthorize("hasRole('xxx')")角色判断
     * 注意：当前实现中角色不加ROLE_前缀，如需加前缀可在getAuthorities方法中处理
     */
    private List<String> roles;

    /**
     * 构造方法：创建登录用户时必需的用户信息和权限列表
     *
     * @param user        系统用户实体对象，不能为空
     * @param permissions 用户拥有的权限标识列表
     */
    public LoginUser(SysUser user, List<String> permissions) {
        this.user = user;
        this.permissions = permissions;
    }

    /**
     * 设置用户的角色列表
     * 
     * @param roles 角色标识列表
     */
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    /**
     * 获取权限集合（去重后的Set版本）
     * <p>
     * 将List形式的permissions转为HashSet，去除重复的权限标识，
     * 便于进行contains判断等集合操作。
     * </p>
     *
     * @return Set<String> 去重后的权限标识集合，永不为null
     */
    public Set<String> getPermissions() {
        return permissions != null ? new HashSet<>(permissions) : new HashSet<>();
    }

    /**
     * 获取角色集合（去重后的Set版本）
     * <p>
     * 将List形式的roles转为HashSet，去除重复的角色标识。
     * </p>
     *
     * @return Set<String> 去重后的角色标识集合，永不为null
     */
    public Set<String> getRoles() {
        return roles != null ? new HashSet<>(roles) : new HashSet<>();
    }

    /**
     * 获取用户的所有授权信息（角色+权限）【Spring Security核心方法】
     * <p>
     * 该方法是UserDetails接口的核心方法，Spring Security在进行权限判断时
     * 会调用此方法获取用户拥有的所有GrantedAuthority集合。
     * </p>
     * <p>
     * 本实现将权限标识和角色标识都封装为SimpleGrantedAuthority对象：
     * 1. 遍历permissions列表，每个权限标识都添加为一个GrantedAuthority
     * 2. 遍历roles列表，每个角色标识也直接添加为GrantedAuthority
     *    （注意：这里没有添加ROLE_前缀，如果使用hasRole()判断需要手动添加前缀或配置）
     * </p>
     *
     * @return Collection<? extends GrantedAuthority> 用户拥有的所有角色和权限的集合
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 使用ArrayList存储所有授权信息（权限+角色）
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        
        // 步骤1：添加所有权限标识
        if (permissions != null) {
            for (String permission : permissions) {
                // 过滤空字符串，避免无效的权限项
                if (permission != null && !permission.isEmpty()) {
                    // 将字符串权限标识包装为SimpleGrantedAuthority对象
                    authorities.add(new SimpleGrantedAuthority(permission));
                    log.debug("添加权限: {}", permission);
                }
            }
        }
        
        // 步骤2：添加所有角色标识，加 ROLE_ 前缀以适配 Spring Security 的 hasRole() 方法
        // hasRole('admin') 内部会自动匹配名为 ROLE_admin 的 GrantedAuthority
        if (roles != null) {
            for (String role : roles) {
                if (role != null && !role.isEmpty()) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
                    log.debug("添加角色: ROLE_{}", role);
                }
            }
        }
        
        // 输出日志，方便调试权限相关问题
        log.info("用户 {} 的权限列表: {}", user.getUsername(), authorities);
        return authorities;
    }

    /**
     * 获取用户的加密密码【Spring Security核心方法】
     * <p>
     * 返回存储在SysUser中的BCrypt加密密码，Spring Security会使用此密码
     * 与前端传入的明文密码（通过PasswordEncoder加密后）进行比对。
     * </p>
     *
     * @return String BCrypt加密后的密码字符串
     */
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    /**
     * 获取用户的登录用户名【Spring Security核心方法】
     * <p>
     * 返回存储在SysUser中的登录账号（username）。
     * </p>
     *
     * @return String 登录用户名
     */
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    /**
     * 判断账号是否未过期【Spring Security核心方法】
     * <p>
     * 当前实现默认返回true，表示账号永久有效。
     * 如果需要实现账号过期功能（如试用期账号），可以根据SysUser中的过期时间字段判断。
     * </p>
     *
     * @return boolean true-账号未过期 false-账号已过期
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * 判断账号是否未被锁定【Spring Security核心方法】
     * <p>
     * 当前实现默认返回true，表示账号不会被锁定。
     * 如果需要实现登录失败多次后锁定账号功能，可在此处判断。
     * </p>
     *
     * @return boolean true-账号未锁定 false-账号已锁定
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 判断密码（凭证）是否未过期【Spring Security核心方法】
     * <p>
     * 当前实现默认返回true，表示密码永久有效。
     * 如果需要实现定期修改密码功能（如90天强制修改密码），可在此处判断。
     * </p>
     *
     * @return boolean true-密码未过期 false-密码已过期
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 判断用户是否启用【Spring Security核心方法】
     * <p>
     * Spring Security在AuthenticationManager.authenticate()认证过程中会调用此方法，
     * 如果返回false，会抛出DisabledException("用户已失效")，导致登录失败。
     * 当前SysUser表没有status字段，因此默认返回true表示所有用户均处于启用状态。
     * 如果后续SysUser表增加了status字段（0-禁用 1-启用），可改为：
     * return user.getStatus() != null && user.getStatus() == 1;
     * </p>
     *
     * @return boolean true-用户已启用 false-用户已禁用
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
} 