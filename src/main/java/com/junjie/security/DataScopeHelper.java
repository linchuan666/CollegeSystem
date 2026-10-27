package com.junjie.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.junjie.domain.po.Student;
import com.junjie.domain.po.Teacher;
import com.junjie.service.StudentService;
import com.junjie.service.TeacherService;
import com.junjie.util.SecurityUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 数据权限解析器
 * <p>
 * 统一处理"根据当前登录用户的角色解析可见数据范围"的逻辑。
 * 该逻辑原先散落在各 Controller 中，既重复又让 Controller 直接依赖 Mapper，
 * 现收拢到这里：Controller 只需调用 resolve() 拿到范围再传给 Service。
 * </p>
 */
@Component
public class DataScopeHelper {

    @Resource
    private TeacherService teacherService;

    @Resource
    private StudentService studentService;

    /**
     * 当前登录用户对应的教师记录（teacher/leader 角色），无则返回 null
     */
    public Teacher getCurrentTeacher() {
        Long userId = SecurityUtils.getCurrentUserId();
        if (userId == null) {
            return null;
        }
        return teacherService.getOne(
                new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, userId), false);
    }

    /**
     * 当前登录用户对应的学生记录（student 角色），无则返回 null
     */
    public Student getCurrentStudent() {
        Long userId = SecurityUtils.getCurrentUserId();
        if (userId == null) {
            return null;
        }
        return studentService.getOne(
                new LambdaQueryWrapper<Student>().eq(Student::getUserId, userId), false);
    }

    /**
     * 解析当前登录用户的数据权限范围
     * <p>
     * 角色 → 范围映射：
     * - student：只查自己的数据（studentId）
     * - teacher：只查自己教授的数据（teacherId）
     * - leader：只查本院系的数据（deptId）
     * - admin：不限制（全部为 null）
     * </p>
     */
    public DataScope resolve() {
        DataScope scope = new DataScope();
        if (SecurityUtils.hasRole("student")) {
            Student student = getCurrentStudent();
            if (student != null) {
                scope.setStudentId(student.getId());
            }
        } else if (SecurityUtils.hasRole("teacher")) {
            Teacher teacher = getCurrentTeacher();
            if (teacher != null) {
                scope.setTeacherId(teacher.getId());
            }
        } else if (SecurityUtils.hasRole("leader")) {
            Teacher teacher = getCurrentTeacher();
            if (teacher != null) {
                scope.setDeptId(teacher.getDeptId());
            }
        }
        return scope;
    }
}
