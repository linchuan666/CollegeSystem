package com.junjie.domain.vo;

import lombok.Data;

/**
 * 课程视图对象
 * <p>
 * 用于课程列表展示，包含课程基本信息以及关联的教师姓名、院系名称。
 * 支持数据权限过滤：
 * - 学生只能看到自己选修的课程
 * - 教师只能看到自己教授的课程
 * - 管理员可以看到所有课程
 * </p>
 */
@Data
public class CourseVO {
    /**
     * 课程ID
     */
    private Long id;
    /**
     * 课程名称
     */
    private String courseName;
    /**
     * 课程编号
     */
    private String courseCode;
    /**
     * 授课教师ID
     */
    private Long teacherId;
    /**
     * 授课教师姓名（关联 sys_user.real_name）
     */
    private String teacherName;
    /**
     * 学分
     */
    private Integer credit;
    /**
     * 总课时
     */
    private Integer classHour;
    /**
     * 课程类型（1-必修 2-选修 3-公选）
     */
    private Integer courseType;
    /**
     * 开课学期
     */
    private String semester;
    /**
     * 上课教室
     */
    private String classroom;
    /**
     * 上课时间
     */
    private String weekTime;
    /**
     * 最大选课人数
     */
    private Integer maxNum;
    /**
     * 开课院系ID
     */
    private Long deptId;
    /**
     * 开课院系名称（关联 department.dept_name）
     */
    private String deptName;
}
