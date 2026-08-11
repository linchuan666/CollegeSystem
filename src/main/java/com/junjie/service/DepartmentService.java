package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Department;

/**
 * 院系（部门）业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<Department>，自动拥有院系表的通用CRUD方法。
 * 后续可扩展院系相关的业务方法，如：查询院系列树、按院系统计师生人数等。
 * </p>
 */
public interface DepartmentService extends IService<Department> {
}
