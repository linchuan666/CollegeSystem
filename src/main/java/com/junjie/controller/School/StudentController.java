package com.junjie.controller.School;


import com.junjie.aspect.annotation.OperationLog;
import com.junjie.domain.po.Student;
import com.junjie.mapper.StudentMapper;
import com.junjie.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 学生管理控制器
 * <p>
 * 该控制器提供学生信息管理的RESTful API接口，支持对学生数据的增删改查操作。
 * </p>
 * <p>
 * 接口路径前缀：/school/student
 * 该路径下的接口需要登录认证后才能访问（在SecurityConfig中未配置为匿名访问）
 * </p>
 */
@RestController
@RequestMapping("/school/student")
public class StudentController {
    /**
     * 学生业务服务，处理学生相关的业务逻辑
     */
    @Resource
    private StudentService studentService;
    /**
     * 学生数据访问层Mapper（预留，当前未直接使用）
     */
    @Autowired
    private StudentMapper studentMapper;

    /**
     * 根据学生ID查询学生详情
     * <p>
     * 通过URL路径中的id参数，调用Service层获取指定学生的完整信息。
     * </p>
     *
     * @param id 学生的唯一标识ID，从URL路径中获取
     * @return Student 匹配的学生实体对象，若不存在则返回null
     */
    @GetMapping("/{id}")
    @OperationLog("根据ID查询学生")
    public Student getById(@PathVariable Long id) {
        // 调用Service层根据ID查询学生信息
        return studentService.getById(id);
    }

    /**
     * 查询所有学生列表
     * <p>
     * 查询数据库中所有学生记录并返回列表，不进行分页。
     * 适用于学生数据量较小的场景，大数据量场景建议使用分页查询。
     * </p>
     *
     * @return List<Student> 所有学生的列表集合
     */
    @GetMapping("/list")
    @OperationLog("查询所有学生列表")
    public List<Student> listAll() {
        // 调用Service层查询全部学生列表
        return studentService.list();
    }

    /**
     * 新增学生信息
     * <p>
     * 接收请求体中的学生JSON数据，调用Service层保存到数据库。
     * 保存成功后返回"新增成功"，失败返回"新增失败"。
     * </p>
     *
     * @param student 学生实体对象，从请求体JSON自动反序列化获得
     * @return String 操作结果提示信息
     */
    @PostMapping
    @OperationLog("新增学生")
    public String save(@RequestBody Student student) {
        // 调用Service层保存学生信息，返回是否成功的布尔值
        boolean flag = studentService.save(student);
        // 根据保存结果返回对应提示信息
        return flag ? "新增成功" : "新增失败";
    }

    /**
     * 根据ID修改学生信息
     * <p>
     * 接收请求体中的学生数据，根据学生ID更新数据库中的对应记录。
     * 注意：请求体中的学生对象必须包含有效的ID字段。
     * </p>
     *
     * @param student 包含更新数据的学生实体对象，必须包含ID
     * @return String 操作结果提示信息
     */
    @PutMapping
    @OperationLog("修改学生信息")
    public String update(@RequestBody Student student) {
        // 调用Service层根据ID更新学生信息
        boolean flag = studentService.updateById(student);
        // 根据更新结果返回对应提示信息
        return flag ? "修改成功" : "修改失败";
    }

    /**
     * 根据ID删除学生信息
     * <p>
     * 通过URL路径中的id参数，删除数据库中对应的学生记录。
     * 删除为物理删除，删除后数据不可恢复。
     * </p>
     *
     * @param id 要删除的学生ID，从URL路径中获取
     * @return String 操作结果提示信息
     */
    @DeleteMapping("/{id}")
    @OperationLog("删除学生")
    public String delete(@PathVariable Long id) {
        // 调用Service层根据ID删除学生记录
        boolean flag = studentService.removeById(id);
        // 根据删除结果返回对应提示信息
        return flag ? "删除成功" : "删除失败";
    }
}
