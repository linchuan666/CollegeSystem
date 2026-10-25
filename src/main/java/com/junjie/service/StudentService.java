package com.junjie.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Student;
import com.junjie.domain.vo.StudentVO;

/**
 * 学生业务服务接口
 * <p>
 * 该接口继承自MyBatis-Plus提供的IService<Student>，自动拥有了针对学生表的
 * 通用CRUD方法，包括：save（新增）、removeById（删除）、updateById（修改）、
 * getById（查询单个）、list（查询全部）、page（分页查询）等方法。
 * </p>
 * <p>
 * 如果需要添加学生相关的复杂业务逻辑（如：按条件查询学生列表、批量导入学生、
 * 学生与课程关联操作等），可以在此接口中定义额外的方法，然后在实现类中实现。
 * </p>
 */
public interface StudentService extends IService<Student> {

    /**
     * 分页查询学生列表（关联姓名、院系名称），支持按姓名、学号搜索和数据权限过滤
     * - teacherId 不为空：只查询选了该教师教授课程的学生
     * - deptId 不为空：只查询该院系的学生（学院领导）
     *
     * @param pageNum   当前页码
     * @param pageSize  每页条数
     * @param realName  姓名（模糊搜索，可为空）
     * @param stuId     学号（模糊搜索，可为空）
     * @param teacherId 教师ID（教师角色传入；admin/leader 传 null）
     * @param deptId    院系ID（学院领导传入；admin/teacher 传 null）
     * @return 学生视图对象分页结果
     */
    IPage<StudentVO> selectStudentPage(int pageNum, int pageSize, String realName, String stuId, Long teacherId, Long deptId);
}
