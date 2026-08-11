package com.junjie.domain.po;

import com.junjie.controller.School.LoginController;
import com.junjie.dto.LoginDTO;
import com.junjie.dto.LoginResponseDTO;
import com.junjie.util.Result;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
public class LoginTest {
    @Autowired
    private LoginController loginController;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    public void loginTest()
    {
        // 先将数据库中admin的密码更新为BCrypt加密后的密文
        // 数据库中存的是明文"123456"，而SecurityConfig使用BCryptPasswordEncoder，
        // 两边比对不上，所以需要先把数据库密码更新为BCrypt加密后的密文
        String rawPassword = "123456";
        String encodedPassword = passwordEncoder.encode(rawPassword);
        jdbcTemplate.update("UPDATE sys_user SET password = ? WHERE username = 'admin'", encodedPassword);
        System.out.println("已更新admin密码为BCrypt密文: " + encodedPassword);

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setUsername("admin");
        loginDTO.setPassword("123456");
        Result<LoginResponseDTO> loginResponseDTOtest = loginController.login(loginDTO);

        System.out.println(loginResponseDTOtest.getData());
    }

}
