package com.junjie.common.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// 自定义元对象处理器
//此处写的是对创建时间,修改时间的处理
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
      //  this.strictInsertFill(metaObject, "createBy", String.class, getCurrentUser());
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
    //    this.strictUpdateFill(metaObject, "updateBy", String.class, getCurrentUser());
    }

//    private String getCurrentUser() {
//        // 可集成 Spring Security / ThreadLocal 获取登录用户
//        return "admin";
//    }
}