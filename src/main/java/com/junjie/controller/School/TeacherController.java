package com.junjie.controller.School;

import com.junjie.aspect.annotation.OperationLog;
import com.junjie.domain.po.SysUser;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.vo.TeacherVO;
import com.junjie.mapper.TeacherMapper;
import com.junjie.service.TeacherService;
import com.junjie.util.Result;
import com.junjie.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAnyRole('admin','teacher','leader','student')")
    public Result<Teacher> getById(@PathVariable Long id) {
        // 调用Service层根据ID查询教师信息
        return Result.success(teacherService.getById(id));
    }

    /**
     * 分页查询教师列表（关联姓名、院系名称），支持按姓名、工号搜索
     * <p>
     * 数据权限控制：
     * - admin：查询全部教师
     * - leader（学院领导）：只查询本院系的教师（通过 deptId 过滤）
     * </p>
     *
     * @param pageNum   当前页码，默认为1
     * @param pageSize  每页条数，默认为10
     * @param realName  姓名（模糊搜索，可为空）
     * @param teacherNo 工号（模糊搜索，可为空）
     * @return IPage<TeacherVO> 分页结果
     */
    @GetMapping("/list")
    @OperationLog("分页查询教师列表")
    @PreAuthorize("hasAnyRole('admin','leader')")
    public Result<IPage<TeacherVO>> listAll(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String realName,
            @RequestParam(required = false) String teacherNo) {
        Long deptId = null;
        // 学院领导角色：只查询本院系的教师
        if (SecurityUtils.hasRole("leader")) {
            SysUser currentUser = SecurityUtils.getCurrentUser();
            if (currentUser != null) {
                Teacher teacher = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, currentUser.getId()));
                if (teacher != null) {
                    deptId = teacher.getDeptId();
                }
            }
        }
        return Result.success(teacherService.selectTeacherPage(pageNum, pageSize, realName, teacherNo, deptId));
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
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Result<Void> save(@RequestBody Teacher teacher) {
        // 调用Service层保存教师信息
        boolean flag = teacherService.save(teacher);
        // 根据保存结果返回对应提示信息
        if (flag) {
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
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
    @PreAuthorize("hasAnyRole('admin','teacher','leader')")
    public Result<Void> update(@RequestBody Teacher teacher) {
        // 调用Service层根据ID更新教师信息
        boolean flag = teacherService.updateById(teacher);
        // 根据更新结果返回对应提示信息
        if (flag) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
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
    @PreAuthorize("hasRole('admin')")
    public Result<Void> delete(@PathVariable Long id) {
        // 调用Service层根据ID删除教师记录
        boolean flag = teacherService.removeById(id);
        // 根据删除结果返回对应提示信息
        if (flag) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
