package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Course;
import com.junjie.domain.vo.CourseVO;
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

    /**
     * 分页查询课程列表（关联教师姓名、院系名称），支持数据权限过滤和搜索
     */
    @Override
    public IPage<CourseVO> selectCoursePage(int pageNum, int pageSize, Long studentId, Long teacherId,
                                            String courseName, String courseCode, String teacherName, Long deptId) {
        Page<CourseVO> page = new Page<>(pageNum, pageSize);
        return this.baseMapper.selectCoursePage(page, studentId, teacherId, courseName, courseCode, teacherName, deptId);
    }
}
