package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.StudentCourse;

/**
 * 学生选课关系业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<StudentCourse>，自动拥有学生选课关联表的通用CRUD方法。
 * 学生选课表是学生表与课程表的中间关联表，用于记录学生选了哪些课程。
 * 后续可扩展选课相关的业务方法，如：学生选课/退课、查询学生已选课程列表、
 * 查询某门课程的选课学生名单、选课人数统计等功能。
 * </p>
 */
public interface StudentCourseService extends IService<StudentCourse> {
}
