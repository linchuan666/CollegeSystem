package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 学生选课关系实体类（student_course表）
 * <p>
 * 对应数据库中的student_course（学生选课关联表），是学生表和课程表的
 * 多对多中间关联表，记录每个学生在各个学期的选课情况。
 * 一个学生可以选多门课，一门课也可以被多个学生选。
 * 支持逻辑删除。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("student_course")
public class StudentCourse extends BaseEntity{
    /**
     * 学生ID，关联student表的主键id，表示是哪位学生的选课记录
     */
    private Long studentId;
    /**
     * 课程ID，关联course表的主键id，表示选的是哪门课程
     */
    private Long courseId;
    /**
     * 选课学期，格式如"2024-2025-1"，标识这次选课属于哪个学期
     */
    private String semester;
    /**
     * 选课状态，1-已选（正常） 2-已退课 3-选课失败（人数已满等） 等
     * 用于区分正常选课记录和退课、失败等异常记录
     */
    private Integer status;
    /**
     * 选课时间，学生执行选课操作的具体时间，用于记录选课先后顺序
     */
    private LocalDateTime selectedTime;
    /**
     * 退课时间，学生执行退课操作的具体时间，仅在status=已退课时有值
     */
    private LocalDateTime dropTime;

    /**
     * 逻辑删除标识，0-未删除 1-已删除
     * <p>
     * 使用@TableLogic注解启用逻辑删除，保护历史选课记录不被物理删除。
     * </p>
     */
    @TableLogic
    private Integer isDeleted;
}
