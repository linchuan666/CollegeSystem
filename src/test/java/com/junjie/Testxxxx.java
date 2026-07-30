package com.junjie;

import com.junjie.service.TestService;
import com.junjie.service.impl.TestServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

//@SpringBootTest
public class Testxxxx {

//    @Autowired
    private TestService testService;
//    @Test
     void contextLoads() {
        testService.test();
    }
}
