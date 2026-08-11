package com.junjie.aspect.annotation;

import java.lang.annotation.*;
/*
    操作日志注解
    标注在Controller 方法上,切面会自动记录该操作
 */
@Target(ElementType.METHOD)      // 只能用在方法上
@Retention(RetentionPolicy.RUNTIME) // 运行时保留
@Documented
public @interface OperationLog {

    /**
     * 操作描述
     */
    String value() default "";

    /**
     * 是否保存请求参数
     */
    boolean saveParams() default true;
}
