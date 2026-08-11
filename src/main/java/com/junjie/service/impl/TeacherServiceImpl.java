package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Teacher;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import org.springframework.stereotype.Service;

/**
 * 教师业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现了教师表的通用CRUD方法。
 * 如需实现教师相关的复杂业务逻辑（如教师与课程关联、职称评定、工资核算等），
 * 可在此类中编写具体代码。
 * </p>
 */
@Service
public class TeacherServiceImpl
        extends ServiceImpl<TeacherMapper, Teacher>
        implements TeacherService {

    // 复杂业务逻辑在这里实现，例如：
    // - 根据教师工号查询教师信息
    // - 查询某院系的所有教师列表
    // - 教师授课信息统计
}