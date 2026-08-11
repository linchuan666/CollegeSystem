package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Teacher;

/**
 * 教师业务服务接口
 * <p>
 * 该接口继承自MyBatis-Plus的IService<Teacher>，自动拥有教师表的通用CRUD方法。
 * 后续可在此扩展教师相关的复杂业务方法，如：按院系查询教师、教师授课管理等。
 * </p>
 */
public interface TeacherService extends IService<Teacher> {

}
