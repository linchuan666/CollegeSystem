package com.junjie.common.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 自定义元对象处理器
 * <p>
 * 该类实现了MyBatis-Plus提供的MetaObjectHandler接口，用于在执行数据库
 * 插入和更新操作时自动填充公共字段（如创建时间、更新时间等）。
 * <p>
 * 实现原理：MyBatis-Plus在执行INSERT或UPDATE语句前，会回调该处理器的对应方法，
 * 开发者可以在此处为实体类的指定字段设置默认值，避免在业务代码中重复手动设置。
 * </p>
 * <p>
 * 使用前提：实体类的对应字段需要标注@TableField(fill = FieldFill.INSERT)
 * 或@TableField(fill = FieldFill.INSERT_UPDATE)注解，才会触发自动填充。
 * </p>
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入操作时的自动填充方法
     * <p>
     * 当MyBatis-Plus执行INSERT操作前会调用此方法，用于自动填充插入时需要设置的字段。
     * 当前填充的字段：
     * 1. createTime（创建时间）：自动填充为当前系统时间LocalDateTime.now()
     * </p>
     * <p>
     * 使用strictInsertFill方法的好处：
     * - 只有当字段值为null时才会填充，不会覆盖用户手动设置的值
     * - 会校验字段是否存在于实体类中，避免拼写错误
     * - 类型安全，指定字段类型后会进行类型校验
     * </p>
     *
     * @param metaObject MyBatis提供的元对象，用于操作实体类的属性
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        // 严格插入填充：只有当createTime字段为null时才设置为当前时间
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        // 预留代码：如需自动填充创建人（createBy），可取消下面注释并实现getCurrentUser方法
        //  this.strictInsertFill(metaObject, "createBy", String.class, getCurrentUser());
    }

    /**
     * 更新操作时的自动填充方法
     * <p>
     * 当MyBatis-Plus执行UPDATE操作前会调用此方法，用于自动填充更新时需要设置的字段。
     * 当前填充的字段：
     * 1. updateTime（更新时间）：自动填充为当前系统时间LocalDateTime.now()
     * </p>
     *
     * @param metaObject MyBatis提供的元对象，用于操作实体类的属性
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        // 严格更新填充：只有当updateTime字段为null时才设置为当前时间
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        // 预留代码：如需自动填充更新人（updateBy），可取消下面注释并实现getCurrentUser方法
        //    this.strictUpdateFill(metaObject, "updateBy", String.class, getCurrentUser());
    }

    /**
     * 获取当前登录用户的方法（预留扩展）
     * <p>
     * 如需自动填充createBy和updateBy字段，可实现该方法获取当前登录用户。
     * 常见实现方式：
     * 1. 集成Spring Security，从SecurityContextHolder中获取认证信息
     * 2. 使用ThreadLocal存储当前请求的用户信息
     * </p>
     *
     * @return 当前登录用户的标识（如用户名或用户ID）
     */
//    private String getCurrentUser() {
//        // 可集成 Spring Security / ThreadLocal 获取登录用户
//        return "admin";
//    }
}