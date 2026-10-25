package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.junjie.domain.po.Course;
import com.junjie.domain.vo.CourseVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 课程数据访问层（Mapper）接口
 * <p>
 * 继承自MyBatis-Plus提供的BaseMapper<Course>，自动拥有针对课程表（course）的
 * 通用CRUD方法，包括：insert（插入）、deleteById（根据ID删除）、updateById（根据ID更新）、
 * selectById（根据ID查询）、selectList（查询列表）等方法。
 * </p>
 * <p>
 * 如需编写复杂的自定义SQL查询（如多表关联、动态条件查询），可在此接口中定义方法，
 * 然后通过注解（@Select、@Update等）或在XML映射文件中编写对应SQL。
 * </p>
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {

    /**
     * 分页查询课程列表，关联教师姓名和院系名称
     * 支持数据权限过滤和搜索：
     * - studentId 不为空时：只查询该学生选修的课程
     * - teacherId 不为空时：只查询该教师教授的课程
     * - deptId 不为空时：只查询该院系的课程（学院领导）
     * - 都为空时：查询全部课程（admin）
     *
     * @param page        分页参数
     * @param studentId   学生ID（学生角色传入，只查自己选的课）
     * @param teacherId   教师ID（教师角色传入，只查自己教的课）
     * @param courseName  课程名称（模糊搜索，可为空）
     * @param courseCode  课程编号（模糊搜索，可为空）
     * @param teacherName 授课教师姓名（模糊搜索，可为空）
     * @param deptId      院系ID（学院领导传入；admin/teacher/student 传 null）
     * @return 课程视图对象分页列表
     */
    IPage<CourseVO> selectCoursePage(@Param("page") Page<CourseVO> page,
                                     @Param("studentId") Long studentId,
                                     @Param("teacherId") Long teacherId,
                                     @Param("courseName") String courseName,
                                     @Param("courseCode") String courseCode,
                                     @Param("teacherName") String teacherName,
                                     @Param("deptId") Long deptId);
}
