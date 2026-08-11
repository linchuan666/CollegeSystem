package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.StudentCourse;
import com.junjie.mapper.StudentCourseMapper;
import com.junjie.service.StudentCourseService;
import org.springframework.stereotype.Service;

/**
 * 学生选课关系业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现学生选课关联表的通用CRUD操作。
 * 学生选课管理是教务系统的重要模块，典型的业务场景包括：
 * 1. 选课：在学期选课开放期间，学生选择课程，需要判断课程容量、选课时间等
 * 2. 退课：学生取消已选课程，需要判断退课时间限制等
 * 3. 课表查询：根据学生已选课程生成个人课表
 * 如需实现以上复杂业务逻辑，可在此类中编写代码。
 * </p>
 */
@Service
public class StudentCourseServiceImpl
        extends ServiceImpl<StudentCourseMapper, StudentCourse>
        implements StudentCourseService
{

}
