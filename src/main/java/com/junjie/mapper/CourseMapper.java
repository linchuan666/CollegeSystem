package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Course;

/**
 * 课程数据访问层（Mapper）接口
 * <p>
 * 继承自MyBatis-Plus提供的BaseMapper<Course>，自动拥有针对课程表（course）的
 * 通用CRUD方法，包括：insert（插入）、deleteById（根据ID删除）、updateById（根据ID更新）、
 * selectById（根据ID查询）、selectList（查询列表）等方法。
 * </p>
 * <p>
 * 如需编写复杂的自定义SQL查询（如多表关联、动态条件查询），可在此接口中定义方法，
 * 然后通过注解（@Select、@Update等）或在XML映射文件中编写对应SQL。
 * </p>
 */
public interface CourseMapper extends BaseMapper<Course> {

}
