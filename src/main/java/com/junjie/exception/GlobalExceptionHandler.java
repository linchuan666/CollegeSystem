package com.junjie.exception;

import com.junjie.util.Result;
import com.junjie.util.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * 全局异常处理器（Global Exception Handler）
 * <p>
 * 统一拦截 Controller 层抛出的异常，转成 {@link Result} 契约返回，
 * 避免异常落到 Spring 默认的错误处理（那会返回与契约不一致的 JSON，甚至泄露内部信息）。
 * </p>
 * <p>
 * 注意：未登录(401) 与 URL 级无权限(403) 由 Spring Security 的
 * {@code AuthenticationEntryPointImpl}/{@code AccessDeniedHandlerImpl}（见 common.config）处理，
 * 本类只兜住进入 DispatcherServlet 之后的异常。
 * </p>
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 认证失败（登录时用户名或密码错误、账号禁用等）
     */
    @ExceptionHandler(AuthenticationException.class)
    public Result<Void> handleAuthenticationException(AuthenticationException e) {
        // 不返回异常原文，避免泄露"用户是否存在"等信息
        log.warn("认证失败: {}", e.getMessage());
        return Result.error(ResultCode.VALIDATE_FAILED, "用户名或密码错误");
    }

    /**
     * 无权限访问（方法级 @PreAuthorize 校验失败）
     */
    @ExceptionHandler(AccessDeniedException.class)
    public Result<Void> handleAccessDeniedException(AccessDeniedException e) {
        log.warn("无权限访问: {}", e.getMessage());
        return Result.error(ResultCode.FORBIDDEN);
    }

    /**
     * 参数校验失败（@Valid / @NotBlank 等 JSR-303 校验）
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("；"));
        log.warn("参数校验失败: {}", message);
        return Result.error(ResultCode.VALIDATE_FAILED, message);
    }

    /**
     * 兜底异常：记录完整堆栈，但只返回通用提示，不泄露内部细节
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("系统异常", e);
        return Result.error(ResultCode.ERROR, "系统异常，请稍后重试");
    }
}
