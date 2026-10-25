package com.junjie.domain.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 成绩视图对象
 * <p>
 * 用于成绩列表展示，包含学生信息、课程信息和成绩详情。
 * 支持数据权限过滤：
 * - 学生只能看到自己的成绩
 * - 教师只能看到自己教授课程的成绩
 * - 管理员可以看到所有成绩
 * </p>
 */
@Data
public class ScoreVO {
    /**
     * 成绩记录ID
     */
    private Long id;
    /**
     * 学生ID
     */
    private Long studentId;
    /**
     * 学号
     */
    private String stuId;
    /**
     * 学生姓名（关联 sys_user.real_name）
     */
    private String studentName;
    /**
     * 学生所在班级（关联 student.class_name），用于按教学班级统计
     */
    private String className;
    /**
     * 课程ID
     */
    private Long courseId;
    /**
     * 课程名称
     */
    private String courseName;
    /**
     * 课程编号
     */
    private String courseCode;
    /**
     * 授课教师姓名（关联 sys_user.real_name）
     */
    private String teacherName;
    /**
     * 开课学期
     */
    private String semester;
    /**
     * 平时成绩
     */
    private BigDecimal usualScore;
    /**
     * 考试成绩
     */
    private BigDecimal examScore;
    /**
     * 总评成绩
     */
    private BigDecimal totalScore;
    /**
     * 成绩等级
     */
    private String gradeLevel;
    /**
     * 备注
     */
    private String remark;
}
