package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.junjie.domain.po.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 系统用户数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<SysUser>，自动拥有系统用户表（sys_user）的通用CRUD方法。
 * 此外还提供了多个与用户权限相关的自定义查询方法：
 * 1. 根据用户名查询用户（用于登录认证）
 * 2. 根据用户ID查询角色列表、角色ID、角色名称
 * 3. 根据用户ID查询权限标识集合
 * 4. 用户分页查询（预留）
 * </p>
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
    /**
     * 根据用户ID查询权限集合
     * <p>
     * 通过用户ID关联查询用户-角色关联表、角色-权限关联表、权限表，
     * 获取该用户拥有的所有权限标识字符串列表。
     * 权限标识通常是形如"system:user:add"的字符串，用于Spring Security的权限控制。
     * </p>
     *
     * @param userId 用户ID
     * @return List<String> 权限标识列表，如["system:user:list", "system:user:add"]
     */
    List<String> selectPermsByUserId(Long userId);

    /**
     * 根据用户ID查询角色标识符集合
     * <p>
     * 通过用户ID关联查询用户-角色关联表和角色表，获取该用户拥有的所有角色标识（key）。
     * 角色标识通常是形如"admin"、"teacher"、"student"的字符串。
     * 用于Spring Security的角色判断（hasRole、hasAnyRole等）。
     * </p>
     *
     * @param userId 用户ID
     * @return List<String> 角色标识列表，如["admin", "teacher"]
     */
    List<String> selectRoleKeysByUserId(Long userId);

    /**
     * 根据用户名查询用户
     * <p>
     * 通过唯一的用户名（登录账号）查询用户的完整信息。
     * 该方法在用户登录认证时被UserDetailsServiceImpl调用，用于加载用户信息。
     * 如果用户名不存在则返回null。
     * </p>
     *
     * @param username 用户名（登录账号），是用户表的唯一索引
     * @return SysUser 匹配的用户实体，不存在则返回null
     */
    SysUser selectUserByUsername(String username);

    /**
     * 分页查询用户列表（预留方法，暂未启用）
     * <p>
     * 支持多条件模糊查询和分页，查询条件包括：用户名、真实姓名、手机号、
     * 用户状态、用户类型。MyBatis-Plus的分页插件会自动拦截并拼接分页SQL。
     * </p>
     *
     * @param page      分页参数，封装了页码、每页大小等信息
     * @param username  用户名（模糊匹配）
     * @param name      真实姓名（模糊匹配）
     * @param phone     手机号（模糊匹配）
     * @param status    用户状态（精确匹配，0-禁用，1-启用）
     * @param userType  用户类型（精确匹配，1-教师，2-学生等）
     * @return IPage<SysUserVO> 分页查询结果，包含数据列表和总条数、总页数等信息
     */
//    IPage<SysUserVO> selectUserList(Page<SysUserVO> page,
//                                    @Param("username") String username,
//                                    @Param("name") String name,
//                                    @Param("phone") String phone,
//                                    @Param("status") Integer status,
//                                    @Param("userType") Integer userType);
//
//    /**
//     * 根据用户ID查询用户（预留方法，暂未启用）
//     * <p>
//     * 查询用户详情VO对象，可能包含关联的角色、部门名称等额外信息。
//     * </p>
//     *
//     * @param userId 用户ID
//     * @return SysUserVO 用户详情视图对象
//     */
//    SysUserVO selectUserById(@Param("userId") Long userId);

    /**
     * 根据用户ID查询角色ID列表
     * <p>
     * 通过用户ID关联查询用户-角色关联表，获取该用户拥有的所有角色的ID列表。
     * 常用于用户角色分配页面的回显，或需要根据角色ID进行后续业务处理的场景。
     * </p>
     *
     * @param userId 用户ID
     * @return List<Long> 角色ID列表，如[1, 2, 3]
     */
    List<Long> selectRoleIdsByUserId(Long userId);

    /**
     * 根据用户ID查询角色名称列表
     * <p>
     * 通过用户ID关联查询用户-角色关联表和角色表，获取该用户拥有的所有角色的中文名称。
     * 与selectRoleKeysByUserId的区别：前者返回角色标识（英文key），此方法返回角色名称（中文name）。
     * 常用于前端页面展示用户的角色信息（如"系统管理员"、"任课教师"）。
     * </p>
     *
     * @param userId 用户ID
     * @return List<String> 角色中文名称列表，如["系统管理员", "任课教师"]
     */
    List<String> selectRoleNamesByUserId(Long userId);
}
