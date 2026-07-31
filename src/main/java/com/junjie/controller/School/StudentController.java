package com.junjie.controller.School;


import com.junjie.domain.po.Student;
import com.junjie.domain.po.Teacher;
import com.junjie.mapper.StudentMapper;
import com.junjie.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/school/student")
public class StudentController {
   @Resource
    private StudentService studentService;
   @Autowired
    private StudentMapper studentMapper;

    // 根据ID查询单条
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    // 查询全部列表
    @GetMapping("/list")
    public List<Student> listAll() {
        return studentService.list();
    }

    // 新增学生
    @PostMapping
    public String save(@RequestBody Student student) {
        boolean flag = studentService.save(student);
        return flag ? "新增成功" : "新增失败";
    }

    // 根据ID修改
    @PutMapping
    public String update(@RequestBody Student student) {
        boolean flag = studentService.updateById(student);
        return flag ? "修改成功" : "修改失败";
    }

    // 根据ID删除
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean flag = studentService.removeById(id);
        return flag ? "删除成功" : "删除失败";
    }
}
