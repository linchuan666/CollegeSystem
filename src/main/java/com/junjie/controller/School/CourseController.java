package com.junjie.controller.School;

import com.junjie.mapper.CourseMapper;
import com.junjie.mapper.StudentCourseMapper;
import com.junjie.service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/school/course")
public class CourseController {
    @Resource
    private CourseService courseService;
    @Resource
    private CourseMapper courseMapper;

}
