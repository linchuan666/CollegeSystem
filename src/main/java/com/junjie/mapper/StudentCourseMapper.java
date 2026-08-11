package com.junjie.mapper;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.StudentCourse;
import com.junjie.domain.po.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 学生选课关系数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<StudentCourse>，自动拥有学生选课关联表（student_course）的通用CRUD方法。
 * 学生选课表是学生表与课程表的多对多中间关联表，记录每个学生选择了哪些课程。
 * </p>
 */
@Mapper
public interface StudentCourseMapper extends BaseMapper<StudentCourse> {
}
