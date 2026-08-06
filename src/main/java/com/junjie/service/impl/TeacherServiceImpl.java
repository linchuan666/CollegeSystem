package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Teacher;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import org.springframework.stereotype.Service;

@Service
public class TeacherServiceImpl
        extends ServiceImpl<TeacherMapper, Teacher>
        implements TeacherService {

// 复杂业务逻辑在这里实现
}