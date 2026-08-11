package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 实体类基类（所有表共有的公共字段）
 * <p>
 * 该类是所有数据库表对应的实体类（PO）的父类，提取了所有表都具有的公共字段，
 * 避免在每个实体类中重复定义。所有继承该基类的实体类会自动拥有以下5个字段。
 * </p>
 * <p>
 * 公共字段的赋值时机：
 * - id：数据库自增，插入时由MySQL自动生成
 * - createTime和updateTime：由MyMetaObjectHandler自动填充（插入和更新时分别设置）
 * - createBy和updateBy：预留字段，后续可集成登录用户信息自动填充
 * </p>
 */
@Data
public class BaseEntity {

    /**
     * 主键ID（自增）
     * <p>
     * 使用MyBatis-Plus的@TableId注解标注为主键字段，
     * type = IdType.AUTO 表示主键由数据库自增生成，插入时不需要手动设置。
     * 使用Long类型支持较大的数据量（MySQL BIGINT）。
     * </p>
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 创建人ID
     * <p>
     * 记录这条数据是由哪个用户创建的，存储用户表（sys_user）的主键ID。
     * 预留字段，后续可集成Spring Security获取当前登录用户ID自动填充。
     * </p>
     */
    private Long createBy;

    /**
     * 创建时间
     * <p>
     * 记录这条数据的插入时间。
     * 在MyMetaObjectHandler.insertFill()中配置了插入时自动填充为当前时间。
     * 需要在对应字段上标注@TableField(fill = FieldFill.INSERT)才会触发填充。
     * </p>
     */
    private LocalDateTime createTime;

    /**
     * 更新人ID
     * <p>
     * 记录这条数据最后一次是由哪个用户修改的，存储用户表的主键ID。
     * 预留字段，后续可集成登录用户信息自动填充。
     * </p>
     */
    private Long updateBy;

    /**
     * 更新时间
     * <p>
     * 记录这条数据最后一次的更新时间。
     * 在MyMetaObjectHandler.updateFill()中配置了更新时自动填充为当前时间。
     * 需要在对应字段上标注@TableField(fill = FieldFill.INSERT_UPDATE)才会触发填充。
     * </p>
     */
    private LocalDateTime updateTime;
}