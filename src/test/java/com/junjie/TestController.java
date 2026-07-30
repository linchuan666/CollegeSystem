package com.junjie;

import com.junjie.controller.HelloController;

import com.junjie.service.TestService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

//测试了HelloController的实现
//由于HelloController和TestService没有一起实现,我将他们一起放到这个类当中测试一下

//@SpringBootTest
public class TestController {
  // @Autowired
  // private HelloController  helloController ;
//   @Autowired
   private TestService testService;
//    @Test
    public void test(){
       // helloController.hello();
        testService.test();
    }
}
