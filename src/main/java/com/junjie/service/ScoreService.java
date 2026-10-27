package com.junjie.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Score;
import com.junjie.domain.vo.ScoreVO;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 成绩业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<Score>，自动拥有成绩表的通用CRUD方法。
 * 后续可扩展成绩相关的业务方法，如：查询学生成绩单、班级成绩排名、
 * 课程平均分统计、成绩导入导出等功能。
 * </p>
 */
public interface ScoreService extends IService<Score> {

    /**
     * 分页查询成绩列表（关联学生、课程、教师信息），支持数据权限过滤、搜索和排序
     *
     * @param pageNum     当前页码
     * @param pageSize    每页条数
     * @param studentId   学生ID（学生角色传入，只查自己的成绩）
     * @param teacherId   教师ID（教师角色传入，只查自己教课的成绩）
     * @param courseName  课程名称（模糊搜索，可为空）
     * @param courseCode  课程编号（模糊搜索，可为空）
     * @param studentName 学生姓名（模糊搜索，教师/admin 可用，可为空）
     * @param stuId       学号（模糊搜索，教师/admin 可用，可为空）
     * @param className   班级名称（模糊搜索，教师/admin 可用，可为空）
     * @param sortBy      排序字段：totalScore/usualScore/examScore/stuId，可为空
     * @param order       排序方向：asc/desc，可为空
     * @return 成绩视图对象分页结果
     */
    IPage<ScoreVO> selectScorePage(int pageNum, int pageSize, Long studentId, Long teacherId,
                                   String courseName, String courseCode, String studentName, String stuId,
                                   String className, Long deptId, String sortBy, String order);

    /**
     * 修改成绩（教师录入/修改学生成绩，自动计算等级）
     * <p>
     * 业务规则：
     * - 平时成绩、考试成绩、总评成绩必须在 0-100 之间
     * - 等级根据总评成绩自动计算：>=90为A，>=80为B，>=70为C，>=60为D，<60为F
     * - 教师只能修改自己教授课程的成绩（由Controller层校验teacherId）
     * </p>
     *
     * @param id          成绩记录ID
     * @param usualScore  平时成绩（0-100）
     * @param examScore   考试成绩（0-100）
     * @param totalScore  总评成绩（0-100）
     * @param remark      备注
     * @return 是否修改成功
     */
    boolean updateScore(Long id, BigDecimal usualScore, BigDecimal examScore, BigDecimal totalScore, String remark);

    /**
     * 根据总评成绩计算等级
     *
     * @param totalScore 总评成绩
     * @return 等级 A/B/C/D/F
     */
    String calcGradeLevel(BigDecimal totalScore);

    /**
     * 按课程+班级统计成绩分布
     *
     * @param courseId  课程ID
     * @param teacherId 教师ID（数据权限）
     * @param className 班级名称
     * @return 统计结果（总人数、及格人数、不及格人数、及格率、平均分、最高分、最低分）
     */
    Map<String, Object> getScoreStats(Long courseId, Long teacherId, String className);

    /**
     * 按教师统计其所有教学班的整体成绩分布
     *
     * @param teacherId 教师ID
     * @return 统计结果（总人数、及格人数、不及格人数、及格率、平均分、最高分、最低分）
     */
    Map<String, Object> getTeacherScoreStats(Long teacherId);

    /**
     * 根据成绩记录ID查询对应的课程ID（用于教师权限校验）
     *
     * @param scoreId 成绩记录ID
     * @return 课程ID
     */
    Long getCourseIdByScoreId(Long scoreId);

    /**
     * 根据课程ID查询授课教师ID（用于教师权限校验）
     *
     * @param courseId 课程ID
     * @return 教师ID
     */
    Long getTeacherIdByCourseId(Long courseId);
}
