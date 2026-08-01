package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Student;
import com.junjie.domain.po.Teacher;
import com.junjie.mapper.StudentMapper;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

@Service
public class TeacherServiceImpl
        extends ServiceImpl<TeacherMapper, Teacher>
        implements TeacherService {

// 复杂业务逻辑在这里实现
}