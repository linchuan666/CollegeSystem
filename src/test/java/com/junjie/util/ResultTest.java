package com.junjie.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class ResultTest {

    @Test
    void successWithoutDataUsesDefaultMessage() {
        Result<Void> result = Result.success();

        assertEquals(200, result.getCode());
        assertEquals("操作成功", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void successWithDataKeepsSameInstance() {
        List<String> data = List.of("a", "b");

        Result<List<String>> result = Result.success(data);

        assertEquals(200, result.getCode());
        assertEquals("操作成功", result.getMessage());
        assertSame(data, result.getData());
    }

    @Test
    void successWithCustomMessageAndData() {
        Result<String> result = Result.success("登录成功", "token");

        assertEquals(200, result.getCode());
        assertEquals("登录成功", result.getMessage());
        assertEquals("token", result.getData());
    }

    @Test
    void defaultErrorUsesServerErrorCode() {
        Result<Void> result = Result.error();

        assertEquals(500, result.getCode());
        assertEquals("操作失败", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void errorWithResultCode() {
        Result<Void> result = Result.error(ResultCode.VALIDATE_FAILED);

        assertEquals(400, result.getCode());
        assertEquals(ResultCode.VALIDATE_FAILED.getMessage(), result.getMessage());
    }

    @Test
    void errorWithResultCodeAndCustomMessage() {
        Result<Void> result = Result.error(ResultCode.UNAUTHORIZED, "token 已失效");

        assertEquals(401, result.getCode());
        assertEquals("token 已失效", result.getMessage());
    }

    @Test
    void errorWithExplicitCodeAndMessage() {
        Result<Void> result = Result.error(403, "无权限");

        assertEquals(403, result.getCode());
        assertEquals("无权限", result.getMessage());
    }
}
