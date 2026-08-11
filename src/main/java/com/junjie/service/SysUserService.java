package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.SysUser;

/**
 * 系统用户业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<SysUser>，自动拥有系统用户表的通用CRUD方法。
 * 系统用户是系统的登录账号主体，与教师、学生等实体通过user_id关联。
 * 后续可扩展用户相关的业务方法，如：根据用户名查询用户、用户角色分配、
 * 重置用户密码、用户状态启用/禁用等功能。
 * </p>
 */
public interface SysUserService extends IService<SysUser> {
}
