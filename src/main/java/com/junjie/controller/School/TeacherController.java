package com.junjie.controller.School;

import com.junjie.aspect.annotation.OperationLog;
import com.junjie.domain.po.Teacher;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 教师管理控制器
 * <p>
 * 该控制器提供教师信息管理的RESTful API接口，支持对教师数据的增删改查操作。
 * </p>
 * <p>
 * 接口路径前缀：/school/teacher
 * 该路径下的接口需要登录认证后才能访问
 * </p>
 */
@RestController
@RequestMapping("/school/teacher")
public class TeacherController {
    /**
     * 教师数据访问层Mapper（预留，当前未直接使用）
     */
    @Resource
    private TeacherMapper teacherMapper;

    /**
     * 教师业务服务，处理教师相关的业务逻辑
     */
    @Autowired
    private TeacherService teacherService;

    /**
     * 根据教师ID查询教师详情
     * <p>
     * 通过URL路径中的id参数，调用Service层获取指定教师的完整信息。
     * </p>
     *
     * @param id 教师的唯一标识ID，从URL路径中获取
     * @return Teacher 匹配的教师实体对象，若不存在则返回null
     */
    @GetMapping("/{id}")
    @OperationLog("根据id查询教师")
    public Teacher getById(@PathVariable Long id) {
        // 调用Service层根据ID查询教师信息
        return teacherService.getById(id);
    }

    /**
     * 查询所有教师列表
     * <p>
     * 查询数据库中所有教师记录并返回列表，不进行分页。
     * </p>
     *
     * @return List<Teacher> 所有教师的列表集合
     */
    @GetMapping("/list")
    @OperationLog("查询所有教师列表")
    public List<Teacher> listAll() {
        // 调用Service层查询全部教师列表
        return teacherService.list();
    }

    /**
     * 新增教师信息
     * <p>
     * 接收请求体中的教师JSON数据，调用Service层保存到数据库。
     * </p>
     *
     * @param teacher 教师实体对象，从请求体JSON自动反序列化获得
     * @return String 操作结果提示信息（"新增成功"或"新增失败"）
     */
    @PostMapping
    @OperationLog("新增教师")
    public String save(@RequestBody Teacher teacher) {
        // 调用Service层保存教师信息
        boolean flag = teacherService.save(teacher);
        // 根据保存结果返回对应提示信息
        return flag ? "新增成功" : "新增失败";
    }

    /**
     * 根据ID修改教师信息
     * <p>
     * 接收请求体中的教师数据，根据教师ID更新数据库中的对应记录。
     * 请求体中的教师对象必须包含有效的ID字段。
     * </p>
     *
     * @param teacher 包含更新数据的教师实体对象，必须包含ID
     * @return String 操作结果提示信息（"修改成功"或"修改失败"）
     */
    @PutMapping
    @OperationLog("修改教师信息")
    public String update(@RequestBody Teacher teacher) {
        // 调用Service层根据ID更新教师信息
        boolean flag = teacherService.updateById(teacher);
        // 根据更新结果返回对应提示信息
        return flag ? "修改成功" : "修改失败";
    }

    /**
     * 根据ID删除教师信息
     * <p>
     * 通过URL路径中的id参数，删除数据库中对应的教师记录。
     * 删除为物理删除，删除后数据不可恢复。
     * </p>
     *
     * @param id 要删除的教师ID，从URL路径中获取
     * @return String 操作结果提示信息（"删除成功"或"删除失败"）
     */
    @DeleteMapping("/{id}")
    @OperationLog("删除教师信息")
    public String delete(@PathVariable Long id) {
        // 调用Service层根据ID删除教师记录
        boolean flag = teacherService.removeById(id);
        // 根据删除结果返回对应提示信息
        return flag ? "删除成功" : "删除失败";
    }
}
