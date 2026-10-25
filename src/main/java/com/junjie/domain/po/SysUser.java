package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 系统用户实体类（sys_user表）
 * <p>
 * 对应数据库中的sys_user（系统用户表），存储系统的登录账号信息。
 * 系统用户是系统的认证主体，所有需要登录的角色（管理员、教师、学生）
 * 都对应一条sys_user记录。各角色的详细信息（教师详情、学生详情）
 * 通过userId分别存储在teacher表和student表中，实现账号与业务信息分离。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user")
public class SysUser extends BaseEntity{
    /**
     * 用户名（登录账号），用户登录时使用的账号，具有全局唯一性，
     * 如"admin"、"teacher001"、"student2024001"
     */
    private String username;
    /**
     * 登录密码，存储BCrypt加密后的密文，严禁存储明文密码。
     * 通过PasswordEncoder加密后存储，登录时使用相同编码器比对
     */
    private String password;
    /**
     * 用户真实姓名，用户的中文姓名，如"张三"、"李老师"，用于页面友好显示
     */
    private String realName;
    /**
     * 手机号码，用户绑定的手机号，可用于短信通知、验证码登录、找回密码等
     */
    private String phone;
    /**
     * 电子邮箱，用户绑定的邮箱，可用于邮件通知、找回密码等功能
     */
    private String email;
    /**
     * 用户角色，决定用户可以访问哪些接口。
     * 可选值：admin（管理员，所有权限）、teacher（教师，可管理课程和成绩）、student（学生，仅查询）
     * 用于Spring Security的@PreAuthorize("hasRole('xxx')")注解进行方法级权限控制
     */
    private String role;
}
