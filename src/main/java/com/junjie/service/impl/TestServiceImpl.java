package com.junjie.service.impl;

import com.junjie.service.TestService;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService{
    public void test(){
        System.out.println("test1111111");
    }
}
