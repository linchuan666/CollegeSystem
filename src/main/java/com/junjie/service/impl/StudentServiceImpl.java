package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Student;
import com.junjie.mapper.StudentMapper;
import com.junjie.service.StudentService;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl
        extends ServiceImpl<StudentMapper, Student>
        implements StudentService {

}
