package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 学生实体类（student表）
 * <p>
 * 对应数据库中的student（学生信息表），存储学校所有学生的个人档案信息，
 * 包括学号、所属院系、班级、性别、出生日期、入学日期等。
 * 学生实体通过userId与sys_user系统用户表关联，实现账号与档案分离。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("student")
public class Student extends BaseEntity {
    /**
     * 关联的系统用户ID，关联sys_user表的主键id
     * 每个学生对应一个系统登录账号，通过该字段关联查询登录信息
     */
    private Long userId;
    /**
     * 学号（学生编号），学校内部的学生唯一标识，如"202401001"，
     * 通常由"入学年份+院系编号+序号"组成，具有全校唯一性
     */
    private String stuId;
    /**
     * 所属院系ID，关联department表的主键id，表示该学生属于哪个学院/系
     */
    private Long deptId;
    /**
     * 班级名称，如"计算机一班"、"软件工程2班"，学生所在的行政班级
     */
    private String className;
    /**
     * 性别，存储值为"男"或"女"（也可设计为1/2数字编码）
     */
    private String gender;
    /**
     * 出生日期，学生的生日，使用LocalDate类型存储（仅日期，无时间）
     */
    private LocalDate birthday;
    /**
     * 入学日期，学生入校报道的日期，用于计算学制、届别等
     */
    private LocalDate enterDate;
    /**
     * 家庭住址，学生的户籍或居住地址，用于邮寄成绩单、联系家长等
     */
    private String address;

}

