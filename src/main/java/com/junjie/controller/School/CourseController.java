package com.junjie.controller.School;

import com.junjie.mapper.CourseMapper;
import com.junjie.mapper.StudentCourseMapper;
import com.junjie.service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 课程管理控制器
 * <p>
 * 该控制器提供课程信息管理的RESTful API接口，用于处理课程相关的HTTP请求。
 * 当前控制器已注入课程Service和Mapper依赖，但尚未实现具体的接口方法，
 * 后续可在此添加课程的增删改查、选课管理等接口。
 * </p>
 * <p>
 * 接口路径前缀：/school/course
 * 该路径下的接口需要登录认证后才能访问
 * </p>
 */
@RestController
@RequestMapping("/school/course")
public class CourseController {
    /**
     * 课程业务服务，处理课程相关的业务逻辑
     */
    @Resource
    private CourseService courseService;
    /**
     * 课程数据访问层Mapper，可直接执行SQL查询
     */
    @Resource
    private CourseMapper courseMapper;

}
