package com.junjie.domain.vo;

import lombok.Data;

import java.time.LocalDate;

/**
 * 学生视图对象（用于列表展示）
 * <p>
 * 关联了 sys_user 表获取真实姓名，关联了 department 表获取院系名称。
 * </p>
 */
@Data
public class StudentVO {
    /** 学生ID */
    private Long id;
    /** 学号 */
    private String stuId;
    /** 真实姓名（来自 sys_user.real_name） */
    private String realName;
    /** 所属院系ID */
    private Long deptId;
    /** 院系名称（来自 department.dept_name） */
    private String deptName;
    /** 班级 */
    private String className;
    /** 性别 */
    private String gender;
    /** 出生日期 */
    private LocalDate birthday;
    /** 入学日期 */
    private LocalDate enterDate;
    /** 家庭住址 */
    private String address;
}
