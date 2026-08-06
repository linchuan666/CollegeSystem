package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.StudentCourse;
import com.junjie.mapper.StudentCourseMapper;
import com.junjie.service.StudentCourseService;
import org.springframework.stereotype.Service;

@Service
public class StudentCourseServiceImpl
        extends ServiceImpl<StudentCourseMapper, StudentCourse>
        implements StudentCourseService
{

}
