package com.junjie.domain.po;

import com.junjie.mapper.TeacherMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
public class TestTeacher {

    @Resource
    private TeacherMapper teacherMapper;

    @Test
    public void testSelect() {
        System.out.println(("----- selectAll method test ------"));
        List<Teacher> teacherList = teacherMapper.selectList(null);
        Assert.isTrue(5 == teacherList.size(), "");
        teacherList.forEach(System.out::println);
    }

}