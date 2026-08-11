package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 教师实体类（teacher表）
 * <p>
 * 对应数据库中的teacher（教师信息表），存储学校所有教师的个人档案信息，
 * 包括工号、职称、研究方向、入职日期、所属院系等。
 * 教师实体通过userId与sys_user系统用户表关联，每位教师对应一个系统登录账号。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("teacher")
public class Teacher extends BaseEntity{
    /**
     * 关联的系统用户ID，关联sys_user表的主键id
     * 每个教师对应一个系统登录账号，通过该字段关联查询登录信息
     */
    private Long userId;
    /**
     * 教师工号，学校内部的教师唯一编号，如"T2020001"，
     * 用于考勤、工资、教务等业务系统中标识教师身份
     */
    private String teacherNo;
    /**
     * 职称，教师的专业技术职务等级，如"教授"、"副教授"、"讲师"、"助教"
     */
    private String title;
    /**
     * 研究方向/专业，教师的主要研究领域或教授专业方向，如"人工智能"、"软件工程"
     */
    private String major;
    /**
     * 入职日期，教师加入学校的日期，用于计算工龄、年假等
     */
    private LocalDate entryDate;
    /**
     * 所属院系ID，关联department表的主键id，表示该教师属于哪个学院/系
     */
    private Long deptId;
    /**
     * 办公/家庭地址，教师的联系地址，用于学校邮寄资料等场景
     */
    private String address;
}