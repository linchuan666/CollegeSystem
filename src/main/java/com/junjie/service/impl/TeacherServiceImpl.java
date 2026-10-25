package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.TeacherVO;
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

    /**
     * 分页查询教师列表（关联姓名、院系名称），支持按姓名、工号搜索
     */
    @Override
    public IPage<TeacherVO> selectTeacherPage(int pageNum, int pageSize, String realName, String teacherNo, Long deptId) {
        Page<TeacherVO> page = new Page<>(pageNum, pageSize);
        return this.baseMapper.selectTeacherPage(page, realName, teacherNo, deptId);
    }
}