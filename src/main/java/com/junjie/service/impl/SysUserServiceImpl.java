package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.SysUser;
import com.junjie.mapper.SysUserMapper;
import com.junjie.service.SysUserService;
import org.springframework.stereotype.Service;

/**
 * 系统用户业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现系统用户表的通用CRUD操作。
 * 系统用户管理通常涉及：用户注册、用户信息修改、密码修改/重置、
 * 用户状态管理（启用/禁用）、角色权限分配等功能。
 * 如需实现以上复杂业务逻辑，可在此类中编写具体代码。
 * 特别注意：涉及密码的操作需要使用PasswordEncoder进行加密处理。
 * </p>
 */
@Service
public class SysUserServiceImpl
        extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {
}
