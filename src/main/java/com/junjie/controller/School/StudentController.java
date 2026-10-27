package com.junjie.controller.School;


import com.junjie.aspect.annotation.OperationLog;
import com.junjie.domain.po.Student;
import com.junjie.domain.po.SysUser;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.StudentVO;
import com.junjie.mapper.StudentMapper;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.StudentService;
import com.junjie.util.Result;
import com.junjie.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 学生管理控制器
 * <p>
 * 该控制器提供学生信息管理的RESTful API接口，支持对学生数据的增删改查操作。
 * </p>
 * <p>
 * 接口路径前缀：/school/student
 * 该路径下的接口需要登录认证后才能访问（在SecurityConfig中未配置为匿名访问）
 * </p>
 */
@RestController
@RequestMapping("/school/student")
public class StudentController {
    /**
     * 学生业务服务，处理学生相关的业务逻辑
     */
    @Resource
    private StudentService studentService;
    /**
     * 学生数据访问层Mapper（预留，当前未直接使用）
     */
    @Autowired
    private StudentMapper studentMapper;
    /**
     * 教师数据访问层Mapper，用于根据当前登录用户查询对应的教师ID
     */
    @Autowired
    private TeacherMapper teacherMapper;

    /**
     * 根据学生ID查询学生详情
     * <p>
     * 通过URL路径中的id参数，调用Service层获取指定学生的完整信息。
     * </p>
     *
     * @param id 学生的唯一标识ID，从URL路径中获取
     * @return Student 匹配的学生实体对象，若不存在则返回null
     */
    @GetMapping("/{id}")
    @OperationLog("根据ID查询学生")
    @PreAuthorize("hasAnyRole('admin','teacher','leader','student')")
    public Result<Student> getById(@PathVariable Long id) {
        // 调用Service层根据ID查询学生信息
        return Result.success(studentService.getById(id));
    }

    /**
     * 分页查询学生列表（关联姓名、院系名称），支持按姓名、学号搜索
     * <p>
     * 数据权限控制：
     * - admin：查询全部学生
     * - teacher：只查询自己教授课程的学生（通过 teacherId 过滤）
     * - leader（学院领导）：只查询本院系的学生（通过 deptId 过滤）
     * - student：禁止访问（学生只能查看自己的课程和成绩）
     * </p>
     *
     * @param pageNum  当前页码，默认为1
     * @param pageSize 每页条数，默认为10
     * @param realName 姓名（模糊搜索，可为空）
     * @param stuId    学号（模糊搜索，可为空）
     * @return IPage<StudentVO> 分页结果
     */
    @GetMapping("/list")
    @OperationLog("分页查询学生列表")
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Result<IPage<StudentVO>> listAll(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String realName,
            @RequestParam(required = false) String stuId) {
        Long teacherId = null;
        Long deptId = null;
        // 教师角色：只查询自己教授课程的学生
        if (SecurityUtils.hasRole("teacher")) {
            SysUser currentUser = SecurityUtils.getCurrentUser();
            if (currentUser != null) {
                Teacher teacher = teacherMapper.selectOne(
                        new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Teacher>()
                                .eq(Teacher::getUserId, currentUser.getId()));
                if (teacher != null) {
                    teacherId = teacher.getId();
                }
            }
        }
        // 学院领导角色：只查询本院系的学生
        else if (SecurityUtils.hasRole("leader")) {
            SysUser currentUser = SecurityUtils.getCurrentUser();
            if (currentUser != null) {
                Teacher teacher = teacherMapper.selectOne(
                        new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Teacher>()
                                .eq(Teacher::getUserId, currentUser.getId()));
                if (teacher != null) {
                    deptId = teacher.getDeptId();
                }
            }
        }
        return Result.success(studentService.selectStudentPage(pageNum, pageSize, realName, stuId, teacherId, deptId));
    }

    /**
     * 新增学生信息
     * <p>
     * 接收请求体中的学生JSON数据，调用Service层保存到数据库。
     * 保存成功后返回"新增成功"，失败返回"新增失败"。
     * </p>
     *
     * @param student 学生实体对象，从请求体JSON自动反序列化获得
     * @return String 操作结果提示信息
     */
    @PostMapping
    @OperationLog("新增学生")
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Result<Void> save(@RequestBody Student student) {
        // 调用Service层保存学生信息，返回是否成功的布尔值
        boolean flag = studentService.save(student);
        // 根据保存结果返回对应提示信息
        if (flag) {
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
    }

    /**
     * 根据ID修改学生信息
     * <p>
     * 接收请求体中的学生数据，根据学生ID更新数据库中的对应记录。
     * 注意：请求体中的学生对象必须包含有效的ID字段。
     * </p>
     *
     * @param student 包含更新数据的学生实体对象，必须包含ID
     * @return String 操作结果提示信息
     */
    @PutMapping
    @OperationLog("修改学生信息")
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Result<Void> update(@RequestBody Student student) {
        // 调用Service层根据ID更新学生信息
        boolean flag = studentService.updateById(student);
        // 根据更新结果返回对应提示信息
        if (flag) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    /**
     * 根据ID删除学生信息
     * <p>
     * 通过URL路径中的id参数，删除数据库中对应的学生记录。
     * 删除为物理删除，删除后数据不可恢复。
     * </p>
     *
     * @param id 要删除的学生ID，从URL路径中获取
     * @return String 操作结果提示信息
     */
    @DeleteMapping("/{id}")
    @OperationLog("删除学生")
    @PreAuthorize("hasRole('admin')")
    @Transactional(rollbackFor = Exception.class)
    public Result<Void> delete(@PathVariable Long id) {
        // 调用Service层根据ID删除学生记录
        boolean flag = studentService.removeById(id);
        // 根据删除结果返回对应提示信息
        if (flag) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
