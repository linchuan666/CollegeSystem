package com.junjie.domain.vo.resp;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class LoginResponseVoTest {

    @Test
    void builderPopulatesAllFields() {
        LoginResponseVo vo = LoginResponseVo.builder()
                .userId(1L)
                .username("admin")
                .realName("管理员")
                .phone("13800000000")
                .email("admin@example.com")
                .teacherId(2L)
                .studentId(3L)
                .deptId(4L)
                .roles(List.of("admin"))
                .permissions(List.of("user:read"))
                .token("jwt-token")
                .build();

        assertEquals(1L, vo.getUserId());
        assertEquals("admin", vo.getUsername());
        assertEquals("管理员", vo.getRealName());
        assertEquals("13800000000", vo.getPhone());
        assertEquals("admin@example.com", vo.getEmail());
        assertEquals(2L, vo.getTeacherId());
        assertEquals(3L, vo.getStudentId());
        assertEquals(4L, vo.getDeptId());
        assertEquals(List.of("admin"), vo.getRoles());
        assertEquals(List.of("user:read"), vo.getPermissions());
        assertEquals("jwt-token", vo.getToken());
    }

    @Test
    void noArgsConstructorWorks() {
        assertNotNull(new LoginResponseVo());
    }
}
