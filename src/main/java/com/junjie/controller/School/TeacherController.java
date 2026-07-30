package com.junjie.controller.School;

import com.junjie.domain.po.Teacher;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/school/teacher")

public class TeacherController {
    @Resource
    private TeacherMapper teacherMapper;

    @Autowired
    private TeacherService teacherService;

    // 根据ID查询单条
    @GetMapping("/{id}")
    public Teacher getById(@PathVariable Long id) {
        return teacherService.getById(id);
    }

    // 查询全部列表
    @GetMapping("/list")
    public List<Teacher> listAll() {
        return teacherService.list();
    }

    // 新增教师
    @PostMapping
    public String save(@RequestBody Teacher teacher) {
        boolean flag = teacherService.save(teacher);
        return flag ? "新增成功" : "新增失败";
    }

    // 根据ID修改
    @PutMapping
    public String update(@RequestBody Teacher teacher) {
        boolean flag = teacherService.updateById(teacher);
        return flag ? "修改成功" : "修改失败";
    }

    // 根据ID删除
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean flag = teacherService.removeById(id);
        return flag ? "删除成功" : "删除失败";
    }
}
