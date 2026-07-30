package com.junjie.common.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.stereotype.Component;

@MapperScan("com.junjie.mapper")
@Component
public class MyBatisPlusConfig {
}
