package com.junjie.common.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * MyBatis-Plus配置类
 * <p>
 * 该配置类负责MyBatis-Plus框架的相关配置，主要包括：
 * 1. 通过@MapperScan注解扫描指定包下的Mapper接口，自动注册为Spring Bean
 * 2. 配置MyBatis-Plus的拦截器，目前主要添加了分页插件
 * </p>
 */
@MapperScan("com.junjie.mapper")
@Component
public class MyBatisPlusConfig {

    /**
     * 配置MyBatis-Plus拦截器并添加分页插件
     * <p>
     * MybatisPlusInterceptor是MyBatis-Plus的核心拦截器，支持添加多种内部拦截器。
     * 本方法主要配置了以下内容：
     * 1. 创建MybatisPlusInterceptor拦截器实例
     * 2. 添加PaginationInnerInterceptor（分页内部拦截器），指定数据库类型为MYSQL
     *    - 该插件会自动拦截分页查询，拼接LIMIT语句实现物理分页
     *    - 指定DbType.MYSQL是为了让插件使用MySQL特有的分页语法
     * </p>
     * <p>
     * 注意事项：
     * - 如果配置多个插件，分页插件需要最后添加（当前只有一个插件，无需考虑）
     * - 如果使用多数据源可以不指定具体DbType，单数据源建议指定以优化性能
     * </p>
     *
     * @return MybatisPlusInterceptor 配置完成的MyBatis-Plus拦截器
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        // 创建MyBatis-Plus拦截器实例
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 添加MySQL分页内部拦截器，实现自动分页功能
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        // 返回配置完成的拦截器
        return interceptor;
    }
}
