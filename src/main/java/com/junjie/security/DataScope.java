package com.junjie.security;

import lombok.Data;

/**
 * 数据权限范围
 * <p>
 * 封装当前登录用户可见的数据范围，与各 Mapper 的过滤条件一一对应：
 * - teacherId：教师角色（只看自己教授课程下的数据）
 * - studentId：学生角色（只看自己的课程/成绩）
 * - deptId：学院领导角色（只看本院系的数据）
 * admin 角色三者均为 null，表示不限制（查询全部）。
 * </p>
 */
@Data
public class DataScope {
    private Long teacherId;
    private Long studentId;
    private Long deptId;
}
