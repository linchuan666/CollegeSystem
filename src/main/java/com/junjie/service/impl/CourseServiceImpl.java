package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Course;
import com.junjie.mapper.CourseMapper;
import com.junjie.service.CourseService;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl
        extends ServiceImpl<CourseMapper,Course>
        implements CourseService{
}
