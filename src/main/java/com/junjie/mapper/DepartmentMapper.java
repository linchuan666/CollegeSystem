package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Department;
import org.apache.ibatis.annotations.Mapper;

/**
 * 院系（部门）数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Department>，自动拥有院系列（department）的通用CRUD方法。
 * 院系表通常用于存储学校的学院、系、专业等组织架构信息。
 * </p>
 */
@Mapper
public interface DepartmentMapper extends BaseMapper<Department> {
}
