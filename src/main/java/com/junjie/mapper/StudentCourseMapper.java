package com.junjie.mapper;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.StudentCourse;
import com.junjie.domain.po.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentCourseMapper extends BaseMapper<StudentCourse> {
}
