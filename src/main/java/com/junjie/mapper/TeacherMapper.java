package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.TeacherVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 教师数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Teacher>，自动拥有教师表（teacher）的通用CRUD方法。
 * 教师表存储学校所有教师的基本信息，如工号、姓名、性别、所属院系、职称、联系方式等。
 * </p>
 */
@Mapper
public interface TeacherMapper extends BaseMapper<Teacher> {

    /**
     * 分页查询教师列表，关联 sys_user 获取姓名，关联 department 获取院系名称
     * 支持按姓名、工号模糊搜索；支持数据权限过滤：
     * - deptId 不为空：只查询该院系的教师（学院领导）
     *
     * @param page      分页参数
     * @param realName  姓名（模糊搜索，可为空）
     * @param teacherNo 工号（模糊搜索，可为空）
     * @param deptId    院系ID（学院领导传入；admin 传 null 查全部）
     * @return 教师视图对象分页列表
     */
    IPage<TeacherVO> selectTeacherPage(@Param("page") Page<TeacherVO> page,
                                       @Param("realName") String realName,
                                       @Param("teacherNo") String teacherNo,
                                       @Param("deptId") Long deptId);
}