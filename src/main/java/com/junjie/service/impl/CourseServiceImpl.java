package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Course;
import com.junjie.mapper.CourseMapper;
import com.junjie.service.CourseService;
import org.springframework.stereotype.Service;

/**
 * 课程业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现课程表的通用CRUD操作。
 * 如需实现选课、退课、课程成绩录入、排课等复杂业务逻辑，
 * 可在此类中编写具体的业务代码。
 * </p>
 */
@Service
public class CourseServiceImpl
        extends ServiceImpl<CourseMapper,Course>
        implements CourseService{
}
