package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 成绩实体类（score表）
 * <p>
 * 对应数据库中的score（成绩信息表），存储学生各门课程的成绩详情，
 * 包括平时成绩、考试成绩、总成绩、成绩等级等信息。支持逻辑删除。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("score")
public class Score extends BaseEntity{
    /**
     * 关联的学生选课记录ID，关联student_course表的主键id
     * 通过该ID可以关联查询到对应的学生、课程、学期等信息
     */
    private Long studentCourseId;
    /**
     * 平时成绩，存储学生的平时分（考勤、作业、课堂表现等），使用BigDecimal精确到小数点后两位
     */
    private BigDecimal usualScore;
    /**
     * 考试成绩，存储学生的期末/期中卷面考试成绩，使用BigDecimal保证分数精度
     */
    private BigDecimal examScore;
    /**
     * 总评成绩，根据平时成绩和考试成绩按一定比例加权计算得出的最终成绩
     * 例如：总成绩 = 平时成绩 * 30% + 考试成绩 * 70%
     */
    private BigDecimal totalScore;
    /**
     * 成绩等级，根据总评成绩划分的等级，如"优秀"(>=90)、"良好"(80-89)、
     * "中等"(70-79)、"及格"(60-69)、"不及格"(<60)，可直接展示给学生
     */
    private String gradeLevel;
    /**
     * 备注信息，教师录入成绩时填写的额外说明，如"缺考"、"作弊"、"缓考"等特殊情况说明
     */
    private String remark;

    /**
     * 逻辑删除标识，0-未删除 1-已删除
     * <p>
     * 使用MyBatis-Plus的@TableLogic注解标注为逻辑删除字段。
     * 删除成绩记录时仅标记为已删除，不物理删除，方便历史追溯和误删恢复。
     * </p>
     */
    @TableLogic
    private Integer isDeleted;
}
