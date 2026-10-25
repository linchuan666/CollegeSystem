package com.junjie.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.TeacherVO;

/**
 * 教师业务服务接口
 * <p>
 * 该接口继承自MyBatis-Plus的IService<Teacher>，自动拥有教师表的通用CRUD方法。
 * 后续可在此扩展教师相关的复杂业务方法，如：按院系查询教师、教师授课管理等。
 * </p>
 */
public interface TeacherService extends IService<Teacher> {

    /**
     * 分页查询教师列表（关联姓名、院系名称），支持按姓名、工号搜索和数据权限过滤
     * - deptId 不为空：只查询该院系的教师（学院领导）
     *
     * @param pageNum   当前页码
     * @param pageSize  每页条数
     * @param realName  姓名（模糊搜索，可为空）
     * @param teacherNo 工号（模糊搜索，可为空）
     * @param deptId    院系ID（学院领导传入；admin 传 null 查全部）
     * @return 教师视图对象分页结果
     */
    IPage<TeacherVO> selectTeacherPage(int pageNum, int pageSize, String realName, String teacherNo, Long deptId);
}
