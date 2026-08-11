package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Student;

/**
 * 学生业务服务接口
 * <p>
 * 该接口继承自MyBatis-Plus提供的IService<Student>，自动拥有了针对学生表的
 * 通用CRUD方法，包括：save（新增）、removeById（删除）、updateById（修改）、
 * getById（查询单个）、list（查询全部）、page（分页查询）等方法。
 * </p>
 * <p>
 * 如果需要添加学生相关的复杂业务逻辑（如：按条件查询学生列表、批量导入学生、
 * 学生与课程关联操作等），可以在此接口中定义额外的方法，然后在实现类中实现。
 * </p>
 */
public interface StudentService extends IService<Student> {

}
