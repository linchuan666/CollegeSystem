package com.junjie.service.impl;


import com.junjie.domain.po.SysUser;
import com.junjie.domain.po.Teacher;
import com.junjie.domain.po.Student;
import com.junjie.dto.LoginDTO;
import com.junjie.dto.LoginResponseDTO;
import com.junjie.mapper.StudentMapper;
import com.junjie.mapper.SysUserMapper;
import com.junjie.mapper.TeacherMapper;
import com.junjie.security.LoginUser;
import com.junjie.service.LoginService;
import com.junjie.util.JwtUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

//import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.permissions;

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
     * 系统菜单数据访问层（预留，暂未启用）
     */
//    @Resource
//    private SysMenuMapper sysMenuMapper;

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
     * 默认头像URL，从配置文件中读取，未配置时使用默认值
     */
    @Value("${default.avatar.url:/api/uploads/avatar/default.jpg}")
    private String defaultAvatarUrl;

    /**
     * 用户登录业务实现
     * <p>
     * 登录流程详解：
     * 1. 将用户输入的用户名和密码封装为UsernamePasswordAuthenticationToken认证令牌
     * 2. 调用AuthenticationManager.authenticate()方法进行身份认证，
     *    该方法内部会调用UserDetailsService加载用户信息，并使用PasswordEncoder比对密码
     * 3. 认证成功后，从返回的Authentication对象中获取Principal（即LoginUser）
     * 4. 从LoginUser中提取SysUser系统用户信息
     * 5. 调用JwtUtil.generateToken()根据用户信息生成JWT Token
     * 6. 使用建造者模式构建LoginResponseDTO，封装用户ID、用户名、真实姓名、Token等返回前端
     * </p>
     * <p>
     * 注意：如果认证失败（用户名不存在或密码错误），AuthenticationManager会抛出
     * AuthenticationException异常，可由全局异常处理器捕获并返回友好提示。
     * </p>
     *
     * @param loginDTO 登录请求数据传输对象，包含用户名(username)和密码(password)
     * @return LoginResponseDTO 登录响应数据，包含用户基本信息和JWT Token
     */
    @Override
    public LoginResponseDTO login(LoginDTO loginDTO) {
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
        return LoginResponseDTO.builder()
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
     * 获取当前登录用户信息（预留方法，暂未启用）
     * <p>
     * 从SecurityContextHolder中获取当前请求线程绑定的认证信息，
     * 解析出登录用户，然后查询数据库获取用户的角色、权限、关联ID等详细信息并返回。
     * </p>
     *
     * @return LoginResponseDTO 当前登录用户的完整信息
     */
//    @Override
//    public LoginResponseDTO getUserInfo() {
//        // 从SecurityContextHolder中获取当前登录用户
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
//        SysUser user = loginUser.getUser();
//
//        // 从数据库中查询用户的角色和权限
//        List<String> roles = sysUserMapper.selectRoleKeysByUserId(user.getId());
//        List<String> permissions = sysUserMapper.selectPermsByUserId(user.getId());
//
//        // 根据用户类型查询对应的teacherId或studentId
//        Long teacherId = null;
//        Long studentId = null;
//
//        if (user.getUserType() != null) {
//            if (user.getUserType() == 1) {
//                // 教师用户
//                Teacher teacher = teacherMapper.selectTeacherByUserId(user.getId());
//                System.out.println("getUserInfo - 查询教师信息 - userId: " + user.getId() + ", username: " + user.getUsername() + ", teacher: " + teacher);
//                if (teacher != null) {
//                    teacherId = teacher.getId();
//                    System.out.println("getUserInfo - 教师用户 " + user.getUsername() + " 的teacherId: " + teacherId);
//                } else {
//                    System.out.println("getUserInfo - 警告：教师用户 " + user.getUsername() + " (userId=" + user.getId() + ") 在teacher表中没有对应记录");
//                }
//            } else if (user.getUserType() == 2) {
//                // 学生用户
//                studentId = studentMapper.selectStudentIdByUserId(user.getId());
//                System.out.println("getUserInfo - 学生用户 " + user.getUsername() + " 的studentId: " + studentId);
//            }
//        }
//
//        // 构建并返回用户信息
//        return LoginResponseDTO.builder()
//                .userId(user.getId())
//                .username(user.getUsername())
//                .name(user.getName())
//                .avatar(getEffectiveAvatarUrl(user.getAvatar()))
//                .userType(user.getUserType())
//                .teacherId(teacherId)
//                .studentId(studentId)
//                .roles(roles)
//                .permissions(permissions)
//                .build();
//    }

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

    /**
     * 获取当前用户菜单列表（预留方法，暂未启用）
     * <p>
     * 根据当前登录用户的ID，从数据库查询该用户拥有权限的菜单树，
     * 并对菜单路径和组件路径进行格式规范化处理后返回。
     * </p>
     *
     * @return List<SysMenu> 格式化后的菜单树列表
     */
//    @Override
//    public List<SysMenu> getUserMenuList() {
//        // 从SecurityContextHolder中获取当前登录用户
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if (authentication == null) {
//            return new ArrayList<>();
//        }
//
//        Object principal = authentication.getPrincipal();
//        if (!(principal instanceof LoginUser)) {
//            return new ArrayList<>();
//        }
//
//        LoginUser loginUser = (LoginUser) principal;
//        SysUser user = loginUser.getUser();
//
//        // 获取用户ID
//        Long userId = user.getId();
//
//        // 从数据库中查询用户菜单
////        List<SysMenu> menuList = sysMenuMapper.selectMenuTreeByUserId(userId);
//
//        // 如果用户菜单为空，检查是否是因为查询方法未实现
////        if (menuList == null || menuList.isEmpty()) {
////            // 获取用户角色
////            List<String> roles = sysUserMapper.selectRoleKeysByUserId(userId);
////
////            // 如果用户是管理员，返回所有菜单
////            if (roles.contains("admin")) {
////                menuList = sysMenuMapper.selectMenuTreeAll();
////            } else {
////                // 这里需要手动构建菜单，或者完善selectMenuTreeByUserId方法
////                // 临时返回空列表
////                menuList = new ArrayList<>();
////            }
////        }
//
//        // 处理菜单数据，确保格式正确
//        if (menuList != null) {
//            for (SysMenu menu : menuList) {
//                // 确保路径以/开头
//                if (menu.getPath() != null && !menu.getPath().isEmpty() && !menu.getPath().startsWith("/")) {
//                    menu.setPath("/" + menu.getPath());
//                }
//
//                // 处理组件路径，确保格式正确
//                if (menu.getComponent() != null && !menu.getComponent().isEmpty()) {
//                    // 如果是Layout组件，保留原样
//                    if ("Layout".equals(menu.getComponent())) {
//                        continue;
//                    }
//
//                    // 如果组件路径不包含 .vue 后缀，则添加
//                    if (!menu.getComponent().endsWith(".vue") &&
//                        !menu.getComponent().equals("Layout")) {
//                        // 检查是否已经包含 index.vue
//                        if (menu.getComponent().endsWith("/index")) {
//                            menu.setComponent(menu.getComponent() + ".vue");
//                        } else if (!menu.getComponent().endsWith("/index.vue")) {
//                            // 检查路径是否以/结尾
//                            if (menu.getComponent().endsWith("/")) {
//                                menu.setComponent(menu.getComponent() + "index.vue");
//                            } else {
//                                // 假设这是一个目录，添加/index.vue
//                                menu.setComponent(menu.getComponent() + "/index.vue");
//                            }
//                        }
//                    }
//                }
//            }
//        }
//
//        return menuList;
//    }

    /**
     * 获取有效的头像URL（预留辅助方法，暂未启用）
     * <p>
     * 对用户的头像URL进行处理：
     * 1. 如果头像为空，则返回默认头像URL
     * 2. 如果头像URL是相对路径且未以/api开头，则自动添加/api前缀
     * 3. 如果是外部链接（http开头）或已包含/api前缀，则原样返回
     * </p>
     *
     * @param avatar 原始头像URL
     * @return String 处理后的有效头像URL
     */
//    private String getEffectiveAvatarUrl(String avatar) {
//        if (avatar == null || avatar.isEmpty()) {
//            return defaultAvatarUrl;
//        }
//        // 如果头像URL不是以http开头（外部链接），且不是以/api开头，则添加/api前缀
//        if (!avatar.startsWith("http") && !avatar.startsWith("/api")) {
//            return "/api" + avatar;
//        }
//        return avatar;
//    }
} 