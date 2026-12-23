package com.junjie.service.impl;


import com.junjie.domain.po.SysUser;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.po.Student;
import com.junjie.domain.vo.resp.LoginResponseVo;
import com.junjie.dto.LoginDTO;
import com.junjie.mapper.StudentMapper;
import com.junjie.mapper.SysUserMapper;
import com.junjie.mapper.TeacherMapper;
import com.junjie.security.LoginUser;
import com.junjie.service.LoginService;
import com.junjie.util.JwtUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 登录认证服务实现类
 * <p>
 * 该类实现了LoginService接口，提供用户登录认证的核心业务逻辑。
 * 主要功能包括：
 * 1. 用户身份认证（通过Spring Security的AuthenticationManager）
 * 2. JWT Token的生成与签发
 * 3. 用户登录状态的清除（登出）
 * </p>
 *
 * @author example
 */
@Service
public class LoginServiceImpl implements LoginService {

    /**
     * Spring Security认证管理器，负责执行身份认证
     */
    @Resource
    private AuthenticationManager authenticationManager;

    /**
     * 系统用户数据访问层，用于操作用户表
     */
    @Resource
    private SysUserMapper sysUserMapper;

    /**
     * 教师数据访问层，用于查询教师关联信息
     */
    @Resource
    private TeacherMapper teacherMapper;

    /**
     * 学生数据访问层，用于查询学生关联信息
     */
    @Resource
    private StudentMapper studentMapper;

    /**
     * JWT工具类，用于生成和验证Token
     */
    @Resource
    private JwtUtil jwtUtil;

    /**
     * 用户登录业务实现
     * <p>
     * 登录流程：
     * 1. 将用户名密码封装为UsernamePasswordAuthenticationToken认证令牌
     * 2. 调用AuthenticationManager.authenticate()认证（失败会抛AuthenticationException）
     * 3. 从返回的Authentication中获取LoginUser，再取出SysUser
     * 4. 查询用户的角色、权限，以及对应的teacherId/studentId/deptId（用于数据权限）
     * 5. 生成JWT Token并封装LoginResponseVo返回
     * </p>
     *
     * @param loginDTO 登录请求数据传输对象，包含用户名(username)和密码(password)
     * @return LoginResponseVo 登录响应数据，包含用户基本信息和JWT Token
     */
    @Override
    public LoginResponseVo login(LoginDTO loginDTO) {
        // 步骤1：创建用户名密码认证令牌，将前端传入的用户名和密码封装为Spring Security可识别的认证对象
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                loginDTO.getUsername(), loginDTO.getPassword());

        // 步骤2：调用认证管理器执行认证，内部会自动调用UserDetailsService和PasswordEncoder
        // 如果认证失败会抛出AuthenticationException异常
        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        // 步骤3：从认证结果中获取Principal（主体），即我们自定义的LoginUser对象
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        // 从LoginUser中提取系统用户的详细信息
        SysUser user = loginUser.getUser();

        // 步骤4：查询用户的角色和权限信息
        List<String> roles = sysUserMapper.selectRoleKeysByUserId(user.getId());
        List<String> permissions = sysUserMapper.selectPermsByUserId(user.getId());

        // 步骤5：根据角色查询对应的业务ID（teacherId 或 studentId），用于数据权限过滤
        Long teacherId = null;
        Long studentId = null;
        Long deptId = null;
        if (roles != null) {
            // 教师或学院领导：都需要查询 teacher 表获取 teacherId 和 deptId
            if (roles.contains("teacher") || roles.contains("leader")) {
                Teacher teacher = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, user.getId()));
                if (teacher != null) {
                    teacherId = teacher.getId();
                    deptId = teacher.getDeptId();
                }
            } else if (roles.contains("student")) {
                Student student = studentMapper.selectOne(
                        new LambdaQueryWrapper<Student>().eq(Student::getUserId, user.getId()));
                if (student != null) {
                    studentId = student.getId();
                }
            }
        }

        // 步骤6：使用JWT工具类，根据登录用户信息生成JWT Token字符串
        String token = jwtUtil.generateToken(loginUser);

        // 步骤7：使用建造者模式（Builder）构建登录响应DTO，封装返回给前端的数据
        return LoginResponseVo.builder()
                .userId(user.getId())                // 用户ID，对应sys_user.id
                .username(user.getUsername())        // 用户名，对应sys_user.username
                .realName(user.getRealName())        // 真实姓名，对应sys_user.real_name
                .phone(user.getPhone())              // 手机号码，对应sys_user.phone
                .email(user.getEmail())              // 电子邮箱，对应sys_user.email
                .teacherId(teacherId)                // 教师ID（教师/学院领导角色有值）
                .studentId(studentId)                // 学生ID（学生角色有值）
                .deptId(deptId)                      // 院系ID（学院领导角色有值）
                .roles(roles)                        // 角色列表，来自关联查询
                .permissions(permissions)            // 权限列表，来自关联查询
                .token(token)                        // 生成的JWT Token
                .build();
    }

    /**
     * 用户登出业务实现
     * <p>
     * 清除当前线程的SecurityContext中的认证信息，使当前Token的认证状态失效。
     * 注意：由于JWT是无状态的，服务端本身不存储Token状态，因此这里仅清除
     * SecurityContextHolder中的认证信息。如果需要实现真正的Token失效，
     * 需要额外实现Token黑名单机制（如Redis存储已注销Token）。
     * </p>
     */
    @Override
    public void logout() {
        // 清除SecurityContextHolder中存储的认证信息
        SecurityContextHolder.clearContext();
    }
}
