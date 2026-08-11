package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Student;
import org.apache.ibatis.annotations.Mapper;

/**
 * 学生数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Student>，自动拥有学生表（student）的通用CRUD方法。
 * 学生表存储学校所有学生的基本信息，如学号、姓名、性别、所属院系、年级、班级等。
 * </p>
 */
@Mapper
public interface StudentMapper extends BaseMapper<Student> {

}
