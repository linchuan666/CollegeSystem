package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 课程实体类（course表）
 * <p>
 * 对应数据库中的course（课程信息表），存储学校开设的所有课程的基本信息，
 * 包括课程名称、授课教师、学分、课时、上课时间地点等。
 * 继承BaseEntity，自动拥有id、createTime等公共字段。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("course")
public class Course extends BaseEntity {
    /**
     * 课程名称，如"高等数学"、"大学英语"、"数据结构"
     */
    private String courseName;
    /**
     * 课程编号，学校内部的课程编码，如"MATH101"，具有唯一性
     */
    private String courseCode;
    /**
     * 授课教师ID，关联teacher表的主键id，表示这门课由哪位教师主讲
     */
    private Long teacherId;
    /**
     * 学分，该门课程对应的学分数，通常为1-6学分，影响学生毕业学分计算
     */
    private Integer credit;
    /**
     * 总课时，该门课程一学期的总学时数，单位为"节/小时"
     */
    private Integer classHour;
    /**
     * 课程类型，1-必修课 2-选修课 3-公选课 等（具体枚举值可根据业务扩展）
     */
    private Integer courseType;
    /**
     * 开课学期，格式如"2024-2025-1"表示2024-2025学年第一学期，或"2024春"
     */
    private String semester;
    /**
     * 上课教室，如"教学楼A-301"、"实验楼B-205"
     */
    private String classroom;
    /**
     * 上课时间（周次/星期/节次），存储格式如"1-16周 星期三 第3-4节"，用于生成课表
     */
    private String weekTime;
    /**
     * 最大选课人数，限制这门课最多允许多少学生选修，用于选课容量控制
     */
    private Integer maxNum;
    /**
     * 开课院系ID，关联department表的主键id，表示这门课属于哪个学院/系开设
     */
    private Long deptId;
}
