package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Teacher;
import org.apache.ibatis.annotations.Mapper;

/**
 * 教师数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Teacher>，自动拥有教师表（teacher）的通用CRUD方法。
 * 教师表存储学校所有教师的基本信息，如工号、姓名、性别、所属院系、职称、联系方式等。
 * </p>
 */
@Mapper
public interface TeacherMapper extends BaseMapper<Teacher> {

}