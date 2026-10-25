package com.junjie.domain.vo;

import lombok.Data;

import java.time.LocalDate;

/**
 * 教师视图对象（用于列表展示）
 * <p>
 * 关联了 sys_user 表获取真实姓名，关联了 department 表获取院系名称。
 * </p>
 */
@Data
public class TeacherVO {
    /** 教师ID */
    private Long id;
    /** 工号 */
    private String teacherNo;
    /** 真实姓名（来自 sys_user.real_name） */
    private String realName;
    /** 职称 */
    private String title;
    /** 专业/研究方向 */
    private String major;
    /** 入职日期 */
    private LocalDate entryDate;
    /** 所属院系ID */
    private Long deptId;
    /** 院系名称（来自 department.dept_name） */
    private String deptName;
    /** 住址 */
    private String address;
}
