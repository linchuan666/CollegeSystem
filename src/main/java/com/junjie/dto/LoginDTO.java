package com.junjie.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户登录请求数据传输对象（DTO）
 * <p>
 * 该类用于封装前端用户登录时提交的请求参数，
 * 主要包含用户名和密码两个必填字段。
 * </p>
 * <p>
 * 使用了JSR-303校验注解@NotBlank，确保参数非空，
 * 在Controller层配合@Valid注解可自动触发参数校验。
 * 同时使用Swagger注解@Schema提供接口文档的元数据说明。
 * </p>
 *
 * @author example
 */
@Data
@Schema(description = "用户登录请求")
public class LoginDTO {

    /**
     * 用户名（登录账号）
     * <p>
     * 用户登录时输入的账号，对应sys_user表的username字段。
     * 使用@NotBlank注解标记为必填项，空值时提示"用户名不能为空"。
     * </p>
     */
    @NotBlank(message = "用户名不能为空")
    @Schema(description = "用户名", example = "admin")
    private String username;

    /**
     * 登录密码
     * <p>
     * 用户登录时输入的密码（明文），后端会使用PasswordEncoder加密后与数据库比对。
     * 使用@NotBlank注解标记为必填项，空值时提示"密码不能为空"。
     * 注意：密码传输建议使用HTTPS协议加密，避免明文被窃取。
     * </p>
     */
    @NotBlank(message = "密码不能为空")
    @Schema(description = "密码", example = "123456")
    private String password;
} 