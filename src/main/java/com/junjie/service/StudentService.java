package com.junjie.service;

import com.junjie.domain.po.Student;

import java.util.ArrayList;
import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    void updateStudent(Student student);
    void deleteStudent(Student student);
    List<Student> selectStudent(Student student);
}
