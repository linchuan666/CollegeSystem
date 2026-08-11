package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 院系（部门）实体类（department表）
 * <p>
 * 对应数据库中的department（院系信息表），存储学校的组织架构信息，
 * 包括各级学院、系部、处室等部门。支持逻辑删除。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("department")
public class Department extends BaseEntity {
    /**
     * 院系名称，如"计算机学院"、"电子信息工程系"、"教务处"
     */
    private String deptName;
    /**
     * 院系编号，学校内部的部门编码，如"CS"、"EE"，具有唯一性
     */
    private String deptCode;
    /**
     * 院系负责人姓名，如院长、系主任、处长等
     */
    private String leaderName;
    /**
     * 院系联系电话，院办/系办的办公电话
     */
    private String phone;
    /**
     * 院系状态，0-停用 1-正常启用，停用的院系在下拉选择等场景中不显示
     */
    private Integer status;

    /**
     * 逻辑删除标识，0-未删除 1-已删除
     * <p>
     * 使用MyBatis-Plus的@TableLogic注解标注为逻辑删除字段。
     * 调用MyBatis-Plus的删除方法时，不会执行物理DELETE语句，
     * 而是执行UPDATE语句将isDeleted字段更新为1；
     * 查询时会自动拼接条件isDeleted = 0，过滤掉已"删除"的记录。
     * </p>
     */
    @TableLogic
    private Integer isDeleted;
}
