package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Department;
import com.junjie.mapper.DepartmentMapper;
import com.junjie.service.DepartmentService;
import org.springframework.stereotype.Service;

/**
 * 院系（部门）业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现院系列的通用CRUD操作。
 * 院系管理通常包括：学院、系、专业等层级结构的组织管理。
 * 如需实现院系树结构查询、层级关联等复杂功能，可在此类中实现。
 * </p>
 */
@Service
public class DepartmentServiceImpl
        extends ServiceImpl<DepartmentMapper,Department>
        implements DepartmentService {
}
