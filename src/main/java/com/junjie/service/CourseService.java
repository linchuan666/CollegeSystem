package com.junjie.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Course;
import com.junjie.domain.vo.CourseVO;

/**
 * 课程业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<Course>，自动拥有课程表的通用CRUD方法。
 * 后续可扩展课程相关的业务方法，如：查询某学期开设的课程、学生选课统计、
 * 课程成绩录入、排课管理等功能。
 * </p>
 */
public interface CourseService extends IService<Course> {

    /**
     * 分页查询课程列表（关联教师姓名、院系名称），支持数据权限过滤和搜索
     *
     * @param pageNum     当前页码
     * @param pageSize    每页条数
     * @param studentId   学生ID（学生角色传入；admin/teacher/leader 传 null）
     * @param teacherId   教师ID（教师角色传入；admin/student/leader 传 null）
     * @param courseName  课程名称（模糊搜索，可为空）
     * @param courseCode  课程编号（模糊搜索，可为空）
     * @param teacherName 授课教师姓名（模糊搜索，可为空）
     * @param deptId      院系ID（学院领导传入；其他角色传 null）
     * @return 课程视图对象分页结果
     */
    IPage<CourseVO> selectCoursePage(int pageNum, int pageSize, Long studentId, Long teacherId,
                                     String courseName, String courseCode, String teacherName, Long deptId);
}
