package com.junjie.domain.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 用户登录响应数据传输对象（DTO）
 * <p>
 * 该类用于封装用户登录成功后返回给前端的数据。
 * 字段与sys_user表对应关系：
 * - userId    ← sys_user.id
 * - username  ← sys_user.username
 * - realName  ← sys_user.real_name
 * - phone     ← sys_user.phone
 * - email     ← sys_user.email
 * 此外还包含JWT Token和角色权限信息（来自关联查询）。
 * </p>
 *
 * @author example
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户登录响应")
public class LoginResponseVo {

    /**
     * 用户ID，对应sys_user表的主键id
     */
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 用户名（登录账号），对应sys_user表的username字段
     */
    @Schema(description = "用户名")
    private String username;

    /**
     * 真实姓名，对应sys_user表的real_name字段
     */
    @Schema(description = "真实姓名")
    private String realName;

    /**
     * 手机号码，对应sys_user表的phone字段
     */
    @Schema(description = "手机号码")
    private String phone;

    /**
     * 电子邮箱，对应sys_user表的email字段
     */
    @Schema(description = "电子邮箱")
    private String email;

    /**
     * 教师ID，仅教师/学院领导角色有值，对应teacher表的主键id
     * 用于教师查询自己教授的课程、所教班级学生等数据权限过滤
     */
    @Schema(description = "教师ID（仅教师/学院领导角色有值）")
    private Long teacherId;

    /**
     * 学生ID，仅学生角色有值，对应student表的主键id
     * 用于学生查询自己的课程、成绩等数据权限过滤
     */
    @Schema(description = "学生ID（仅学生角色有值）")
    private Long studentId;

    /**
     * 所属院系ID，仅学院领导角色有值，对应teacher表的dept_id
     * 用于学院领导按院系过滤学生、教师、课程、成绩等数据
     */
    @Schema(description = "所属院系ID（仅学院领导角色有值）")
    private Long deptId;

    /**
     * 用户角色标识列表，来自角色关联查询，用于前端菜单渲染和权限判断
     */
    @Schema(description = "角色列表")
    private List<String> roles;

    /**
     * 用户权限标识列表，来自权限关联查询，用于前端按钮级别的权限控制
     */
    @Schema(description = "权限列表")
    private List<String> permissions;

    /**
     * JWT访问令牌，用户后续请求时携带在请求头Authorization中用于身份认证
     * 格式：Bearer {token}
     */
    @Schema(description = "token")
    private String token;
}
