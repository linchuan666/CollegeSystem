package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Course;

/**
 * 课程业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<Course>，自动拥有课程表的通用CRUD方法。
 * 后续可扩展课程相关的业务方法，如：查询某学期开设的课程、学生选课统计、
 * 课程成绩录入、排课管理等功能。
 * </p>
 */
public interface CourseService extends IService<Course> {
}
