package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Department;
import com.junjie.mapper.DepartmentMapper;
import com.junjie.service.DepartmentService;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl
        extends ServiceImpl<DepartmentMapper,Department>
        implements DepartmentService {
}
