package com.junjie.security;


import com.junjie.domain.po.SysUser;
import com.junjie.mapper.SysUserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

//import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.permissions;
//import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.permissions;
//import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

/**
 * 用户详情服务实现类（Spring Security认证时自动调用）
 * <p>
 * 该类实现了Spring Security提供的UserDetailsService接口，是整个认证流程的关键组件。
 * 当用户登录时（调用AuthenticationManager.authenticate()），Spring Security会
 * 自动调用loadUserByUsername方法根据用户名从数据库加载用户的完整信息。
 * </p>
 * <p>
 * 加载的数据包括：
 * 1. 用户的基本信息（用户名、加密密码等）
 * 2. 用户拥有的权限标识列表
 * 3. 用户拥有的角色标识列表
 * 这些数据会被封装为LoginUser（UserDetails）对象返回，供后续认证比对和权限判断使用。
 * </p>
 *
 * @author example
 */
@Service
@Slf4j
public class UserDetailsServiceImpl implements UserDetailsService {

    /**
     * 系统用户Mapper，用于操作用户表相关的查询
     */
    @Resource
    private SysUserMapper sysUserMapper;

    /**
     * 根据用户名加载用户详情【Spring Security自动调用的核心方法】
     * <p>
     * 该方法是UserDetailsService接口的唯一方法，在以下场景被Spring Security自动调用：
     * 1. 用户登录认证时：AuthenticationManager需要对比密码时，会先调用此方法加载用户信息
     * 2. JWT Token认证时：JwtAuthenticationFilter从Token中解析出用户名后，会调用此方法加载完整用户信息
     * </p>
     * <p>
     * 处理流程：
     * 1. 根据用户名查询sys_user表，如果找不到则抛出UsernameNotFoundException
     * 2. 根据用户ID查询用户的权限标识列表（用于权限判断）
     * 3. 根据用户ID查询用户的角色标识列表（用于角色判断）
     * 4. 将SysUser、权限列表、角色列表封装为自定义的LoginUser对象并返回
     * </p>
     *
     * @param username 登录用户名（前端传入的登录账号）
     * @return UserDetails 封装了用户完整信息的UserDetails对象（实际是LoginUser）
     * @throws UsernameNotFoundException 当用户名在数据库中不存在时抛出此异常
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("加载用户信息: {}", username);
        
        // 步骤1：根据用户名从sys_user表查询用户基本信息
        SysUser user = sysUserMapper.selectUserByUsername(username);
        if (user == null) {
            // 用户不存在时抛出UsernameNotFoundException，Spring Security会捕获并返回认证失败
            log.warn("用户名 {} 不存在", username);
            throw new UsernameNotFoundException("用户名不存在");
        }

        // 步骤2：根据用户ID查询用户所拥有的权限标识列表
        // 权限标识格式示例：["system:user:list", "system:user:add", "score:edit"]
        List<String> permissions = sysUserMapper.selectPermsByUserId(user.getId());
        log.info("用户 {} 的权限列表: {}", username, permissions);

        // 步骤3：根据用户ID查询用户所拥有的角色标识列表
        // 角色标识格式示例：["admin", "teacher", "student"]
        List<String> roles = sysUserMapper.selectRoleKeysByUserId(user.getId());
        log.info("用户 {} 的角色列表: {}", username, roles);

        // 步骤4：构建LoginUser对象，封装用户信息、权限、角色
        // LoginUser实现了UserDetails接口，是Spring Security认可的用户信息载体
        LoginUser loginUser = new LoginUser(user, permissions);
        loginUser.setRoles(roles);

        // 返回构建完成的用户详情对象，Spring Security会进行密码比对和权限存储
        return loginUser;
    }
} 