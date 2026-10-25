package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Student;
import com.junjie.domain.vo.StudentVO;
import com.junjie.mapper.StudentMapper;
import com.junjie.service.StudentService;
import org.springframework.stereotype.Service;

/**
 * 学生业务服务实现类
 * <p>
 * 该类继承自MyBatis-Plus提供的ServiceImpl<StudentMapper, Student>，
 * 自动实现了StudentService接口中继承自IService的所有通用CRUD方法。
 * ServiceImpl内部通过泛型参数StudentMapper自动注入了Mapper层，
 * 因此无需手动调用Mapper即可使用基础的数据库操作方法。
 * </p>
 * <p>
 * 如果需要实现StudentService接口中新增的复杂业务方法，可在此类中编写具体逻辑。
 * 可通过this.baseMapper直接调用StudentMapper中的自定义SQL方法，
 * 也可通过this.getBaseMapper()获取Mapper实例进行操作。
 * </p>
 */
@Service
public class StudentServiceImpl
        extends ServiceImpl<StudentMapper, Student>
        implements StudentService {

    /**
     * 分页查询学生列表（关联姓名、院系名称），支持按姓名、学号搜索
     * 教师角色传入 teacherId 时只查询自己教授课程的学生
     */
    @Override
    public IPage<StudentVO> selectStudentPage(int pageNum, int pageSize, String realName, String stuId, Long teacherId, Long deptId) {
        Page<StudentVO> page = new Page<>(pageNum, pageSize);
        return this.baseMapper.selectStudentPage(page, realName, stuId, teacherId, deptId);
    }
}
