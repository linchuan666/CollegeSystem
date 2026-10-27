package com.junjie.controller.School;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.junjie.aspect.annotation.OperationLog;
import com.junjie.domain.po.Student;
import com.junjie.domain.po.SysUser;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.CourseVO;
import com.junjie.mapper.CourseMapper;
import com.junjie.mapper.StudentMapper;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.CourseService;
import com.junjie.util.Result;
import com.junjie.util.SecurityUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 课程管理控制器
 * <p>
 * 该控制器提供课程信息管理的RESTful API接口。
 * 数据权限控制：
 * - admin：查询所有课程
 * - teacher：只查询自己教授的课程
 * - student：只查询自己选修的课程
 * </p>
 * <p>
 * 接口路径前缀：/school/course
 * 该路径下的接口需要登录认证后才能访问
 * </p>
 */
@RestController
@RequestMapping("/school/course")
public class CourseController {
    /**
     * 课程业务服务，处理课程相关的业务逻辑
     */
    @Resource
    private CourseService courseService;
    /**
     * 课程数据访问层Mapper
     */
    @Resource
    private CourseMapper courseMapper;
    /**
     * 教师数据访问层Mapper，用于查询当前登录教师的ID
     */
    @Resource
    private TeacherMapper teacherMapper;
    /**
     * 学生数据访问层Mapper，用于查询当前登录学生的ID
     */
    @Resource
    private StudentMapper studentMapper;

    /**
     * 分页查询课程列表（关联教师姓名、院系名称）
     * <p>
     * 数据权限控制：
     * - admin：查询全部课程
     * - teacher：只查询自己教授的课程
     * - student：只查询自己选修的课程
     * - leader（学院领导）：只查询本院系的课程
     * </p>
     *
     * @param pageNum  当前页码，默认为1
     * @param pageSize 每页条数，默认为10
     * @return IPage<CourseVO> 分页结果
     */
    @GetMapping("/list")
    @OperationLog("分页查询课程列表")
    @PreAuthorize("hasAnyRole('admin','teacher','student','leader')")
    public Result<IPage<CourseVO>> listAll(@RequestParam(defaultValue = "1") int pageNum,
                                   @RequestParam(defaultValue = "10") int pageSize,
                                   @RequestParam(required = false) String courseName,
                                   @RequestParam(required = false) String courseCode,
                                   @RequestParam(required = false) String teacherName) {
        Long studentId = null;
        Long teacherId = null;
        Long deptId = null;
        SysUser currentUser = SecurityUtils.getCurrentUser();
        if (currentUser != null) {
            if (SecurityUtils.hasRole("student")) {
                Student student = studentMapper.selectOne(
                        new LambdaQueryWrapper<Student>().eq(Student::getUserId, currentUser.getId()));
                if (student != null) studentId = student.getId();
            } else if (SecurityUtils.hasRole("teacher")) {
                Teacher teacher = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
                if (teacher != null) teacherId = teacher.getId();
            } else if (SecurityUtils.hasRole("leader")) {
                Teacher teacher = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
                if (teacher != null) deptId = teacher.getDeptId();
            }
        }
        return Result.success(courseService.selectCoursePage(pageNum, pageSize, studentId, teacherId,
                courseName, courseCode, teacherName, deptId));
    }
}
