package com.junjie.controller.School;


import com.junjie.domain.po.Student;
import com.junjie.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/school")
public class StudentController {
    @ResponseBody
    @RequestMapping("/selectStudent")
    public Student selectStudent(@RequestBody Student student){
        studentService.selectStudent(student);
        System.out.println("selectStudent");
        return student;
    }
    @ResponseBody
    @RequestMapping("/updatestudent")
    public Student updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        System.out.println("updateStudent");
        return student;
    }
    @ResponseBody
    @RequestMapping("/deletestudent")
    public Student deleteStudent(@RequestBody Student student){
        studentService.deleteStudent(student);
        System.out.println("deleteStudent");
        return student;
    }
    @ResponseBody
    @RequestMapping("/addstudent")
    public Student addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        System.out.println("addStudent");
        return student;
    }
    @Autowired
    private StudentService studentService;

}
