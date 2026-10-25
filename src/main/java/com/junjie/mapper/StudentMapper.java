package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.junjie.domain.po.Student;
import com.junjie.domain.vo.StudentVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 学生数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Student>，自动拥有学生表（student）的通用CRUD方法。
 * 学生表存储学校所有学生的基本信息，如学号、姓名、性别、所属院系、年级、班级等。
 * </p>
 */
@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    /**
     * 分页查询学生列表，关联 sys_user 获取姓名，关联 department 获取院系名称
     * 支持按姓名、学号模糊搜索；支持数据权限过滤：
     * - teacherId 不为空：只查询选了该教师教授课程的学生
     * - deptId 不为空：只查询该院系的学生（学院领导）
     *
     * @param page      分页参数
     * @param realName  姓名（模糊搜索，可为空）
     * @param stuId     学号（模糊搜索，可为空）
     * @param teacherId 教师ID（教师角色传入；admin/leader 传 null）
     * @param deptId    院系ID（学院领导传入；admin/teacher 传 null）
     * @return 学生视图对象分页列表
     */
    IPage<StudentVO> selectStudentPage(@Param("page") Page<StudentVO> page,
                                       @Param("realName") String realName,
                                       @Param("stuId") String stuId,
                                       @Param("teacherId") Long teacherId,
                                       @Param("deptId") Long deptId);
}
