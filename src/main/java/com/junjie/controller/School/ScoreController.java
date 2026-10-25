package com.junjie.controller.School;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.junjie.aspect.annotation.OperationLog;
import com.junjie.domain.po.Score;
import com.junjie.domain.po.Student;
import com.junjie.domain.po.SysUser;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.ScoreVO;
import com.junjie.mapper.ScoreMapper;
import com.junjie.mapper.StudentMapper;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.ScoreService;
import com.junjie.util.SecurityUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 成绩管理控制器
 * <p>
 * 该控制器提供成绩信息查询、修改、统计的RESTful API接口。
 * 数据权限控制：
 * - admin：查询/修改所有成绩
 * - teacher：只查询/修改自己教授课程的成绩
 * - student：只查询自己的成绩（不可修改）
 * </p>
 * <p>
 * 接口路径前缀：/school/score
 * 该路径下的接口需要登录认证后才能访问
 * </p>
 */
@RestController
@RequestMapping("/school/score")
public class ScoreController {

    /**
     * 成绩业务服务
     */
    @Resource
    private ScoreService scoreService;
    /**
     * 成绩数据访问层Mapper，用于校验成绩归属
     */
    @Resource
    private ScoreMapper scoreMapper;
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
     * 分页查询成绩列表（关联学生、课程、教师信息），支持搜索和排序
     * <p>
     * 数据权限控制：
     * - admin：查询全部成绩
     * - teacher：只查询自己教授课程的成绩
     * - student：只查询自己的成绩
     * </p>
     *
     * @param pageNum     当前页码，默认为1
     * @param pageSize    每页条数，默认为10
     * @param courseName  课程名称（模糊搜索）
     * @param courseCode  课程编号（模糊搜索）
     * @param studentName 学生姓名（模糊搜索，教师/admin 可用）
     * @param stuId       学号（模糊搜索，教师/admin 可用）
     * @param className   班级名称（模糊搜索，教师/admin 可用）
     * @param sortBy      排序字段：totalScore/usualScore/examScore/stuId
     * @param order       排序方向：asc/desc
     * @return IPage<ScoreVO> 分页结果
     */
    @GetMapping("/list")
    @OperationLog("分页查询成绩列表")
    @PreAuthorize("hasAnyRole('admin','teacher','student','leader')")
    public IPage<ScoreVO> listAll(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String courseName,
            @RequestParam(required = false) String courseCode,
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) String stuId,
            @RequestParam(required = false) String className,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String order) {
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
        return scoreService.selectScorePage(pageNum, pageSize, studentId, teacherId,
                courseName, courseCode, studentName, stuId, className, deptId, sortBy, order);
    }

    /**
     * 修改学生成绩（教师录入/修改成绩 + 备注）
     * <p>
     * 数据权限控制：
     * - admin：可修改任意成绩
     * - teacher：只能修改自己教授课程的成绩（通过校验成绩记录的课程是否属于该教师）
     * - student：禁止修改
     * </p>
     *
     * @param params 请求体，包含 id、usualScore、examScore、totalScore、remark
     * @return 操作结果
     */
    @PutMapping
    @OperationLog("修改学生成绩")
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Map<String, Object> update(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            Long id = Long.valueOf(params.get("id").toString());
            BigDecimal usualScore = params.get("usualScore") != null ? new BigDecimal(params.get("usualScore").toString()) : null;
            BigDecimal examScore = params.get("examScore") != null ? new BigDecimal(params.get("examScore").toString()) : null;
            BigDecimal totalScore = params.get("totalScore") != null ? new BigDecimal(params.get("totalScore").toString()) : null;
            String remark = params.get("remark") != null ? params.get("remark").toString() : null;

            // 分数范围校验
            if (usualScore != null && (usualScore.compareTo(BigDecimal.ZERO) < 0 || usualScore.compareTo(new BigDecimal(100)) > 0)) {
                result.put("success", false);
                result.put("message", "平时成绩必须在0-100之间");
                return result;
            }
            if (examScore != null && (examScore.compareTo(BigDecimal.ZERO) < 0 || examScore.compareTo(new BigDecimal(100)) > 0)) {
                result.put("success", false);
                result.put("message", "考试成绩必须在0-100之间");
                return result;
            }
            if (totalScore != null && (totalScore.compareTo(BigDecimal.ZERO) < 0 || totalScore.compareTo(new BigDecimal(100)) > 0)) {
                result.put("success", false);
                result.put("message", "总评成绩必须在0-100之间");
                return result;
            }

            // 教师权限校验：只能修改自己教授课程的成绩
            if (SecurityUtils.hasRole("teacher")) {
                SysUser currentUser = SecurityUtils.getCurrentUser();
                Teacher teacher = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
                if (teacher == null) {
                    result.put("success", false);
                    result.put("message", "教师信息不存在");
                    return result;
                }
                Score score = scoreService.getById(id);
                if (score == null) {
                    result.put("success", false);
                    result.put("message", "成绩记录不存在");
                    return result;
                }
                Long courseId = scoreMapper.selectCourseIdByScoreId(id);
                Long courseTeacherId = scoreMapper.selectTeacherIdByCourseId(courseId);
                if (!teacher.getId().equals(courseTeacherId)) {
                    result.put("success", false);
                    result.put("message", "无权修改非自己教授课程的成绩");
                    return result;
                }
            }
            // 学院领导权限校验：只能修改本院系教师教授课程的成绩
            else if (SecurityUtils.hasRole("leader")) {
                SysUser currentUser = SecurityUtils.getCurrentUser();
                Teacher leader = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
                if (leader == null) {
                    result.put("success", false);
                    result.put("message", "领导信息不存在");
                    return result;
                }
                Long courseId = scoreMapper.selectCourseIdByScoreId(id);
                Long courseTeacherId = scoreMapper.selectTeacherIdByCourseId(courseId);
                Teacher courseTeacher = teacherMapper.selectById(courseTeacherId);
                if (courseTeacher == null || !leader.getDeptId().equals(courseTeacher.getDeptId())) {
                    result.put("success", false);
                    result.put("message", "无权修改非本院系教师课程的成绩");
                    return result;
                }
            }

            boolean flag = scoreService.updateScore(id, usualScore, examScore, totalScore, remark);
            result.put("success", flag);
            result.put("message", flag ? "修改成功" : "修改失败");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "修改异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 按课程+班级统计成绩分布（及格人数、不及格人数、及格率、平均分、最高分、最低分）
     * <p>
     * 数据权限控制：
     * - admin：可统计任意课程+班级
     * - teacher：只能统计自己教授课程的成绩
     * - student：禁止访问
     * </p>
     *
     * @param courseId  课程ID
     * @param className 班级名称
     * @return 统计结果
     */
    @GetMapping("/stats")
    @OperationLog("成绩统计")
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Map<String, Object> stats(
            @RequestParam Long courseId,
            @RequestParam String className) {
        Long teacherId = null;
        if (SecurityUtils.hasRole("teacher")) {
            SysUser currentUser = SecurityUtils.getCurrentUser();
            Teacher teacher = teacherMapper.selectOne(
                    new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
            if (teacher != null) teacherId = teacher.getId();
        }
        return scoreService.getScoreStats(courseId, teacherId, className);
    }

    /**
     * 按教师统计其所有教学班的整体成绩分布（及格率、平均分等）
     * <p>
     * 数据权限控制：
     * - admin：可统计任意教师
     * - leader（学院领导）：只能统计本院系教师（通过校验教师的 deptId）
     * - teacher：只能统计自己
     * - student：禁止访问
     * </p>
     *
     * @param teacherId 教师ID
     * @return 统计结果
     */
    @GetMapping("/teacher-stats")
    @OperationLog("教师整体成绩统计")
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Map<String, Object> teacherStats(@RequestParam Long teacherId) {
        // 教师只能查看自己的统计
        if (SecurityUtils.hasRole("teacher")) {
            SysUser currentUser = SecurityUtils.getCurrentUser();
            Teacher self = teacherMapper.selectOne(
                    new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
            if (self == null || !self.getId().equals(teacherId)) {
                Map<String, Object> err = new HashMap<>();
                err.put("error", "无权查看其他教师的统计");
                return err;
            }
        }
        // 学院领导只能查看本院系教师的统计
        else if (SecurityUtils.hasRole("leader")) {
            SysUser currentUser = SecurityUtils.getCurrentUser();
            Teacher leader = teacherMapper.selectOne(
                    new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
            Teacher target = teacherMapper.selectById(teacherId);
            if (leader == null || target == null || !leader.getDeptId().equals(target.getDeptId())) {
                Map<String, Object> err = new HashMap<>();
                err.put("error", "无权查看其他院系教师的统计");
                return err;
            }
        }
        return scoreService.getTeacherScoreStats(teacherId);
    }
}
