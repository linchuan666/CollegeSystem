# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

高校管理系统（学生 / 教师 / 课程 / 成绩管理），分为两部分：

- **后端** — Spring Boot 2.6.13 + MyBatis-Plus + Spring Security（JWT）+ AOP，Maven，Java 17。源码在 `src/main/java/com/junjie`。
- **前端** — Vue 3 + TypeScript + Vite + Element Plus + vue-router + axios，位于 `vue/CollegeSystemVue3/`。

根目录的 `frontend/` 目录是**废弃的空壳**（`src/` 下为空子目录，另有过期的 `dist/`）——忽略它即可，真正的前端是 `vue/CollegeSystemVue3/`。

## 常用命令

### 后端（在仓库根目录执行）

```bash
mvn spring-boot:run          # 启动，监听 8080 端口（需本地 MySQL）
mvn test                     # 运行全部测试
mvn -Dtest=ScoreMapperTest test              # 运行单个测试类
mvn -Dtest=ScoreMapperTest#testAddTenPoints test   # 运行单个测试方法
mvn package                  # 打包 jar
```

没有 Maven Wrapper（`mvnw`），需使用系统自带的 `mvn`。默认 profile（`application.yml`）连接 `localhost:3306/collegesystem`（用户名 `root`，密码 `Root@0621`）。另有 profile：`dev`（8081，上下文 `/dev-api`）、`pro`（8083，`/pro-api`）、`test`（8084，`/test-api`）。

### 前端（在 `vue/CollegeSystemVue3/` 目录执行）

```bash
npm install
npm run dev          # Vite 开发服务器，端口 5173；将 /api 代理到 http://127.0.0.1:8080（并去掉 /api 前缀）
npm run build        # 类型检查 + 生产构建
npm run type-check   # 仅 vue-tsc 类型检查
```

## 架构

### 后端分层（`com.junjie`）

标准 Controller → Service → Mapper 分层，基于 MyBatis-Plus：

- `controller/School/` — REST 控制器（`LoginController`、`StudentController`、`TeacherController`、`CourseController`、`ScoreController`）。
- `service/` + `service/impl/` — 接口继承 MyBatis-Plus 的 `IService`；实现类继承 `ServiceImpl<Mapper, Entity>`（通用 CRUD 已继承，只编写自定义逻辑）。
- `mapper/` — MyBatis-Plus 的 `BaseMapper` 接口。自定义 SQL 写在 `src/main/resources/mapper/*.xml`（如 `StudentMapper.xml`、`ScoreMapper.xml`、`SysUserMapper.xml`）。
- `domain/po` — 实体类，多数继承 `BaseEntity`（`id`、`createBy/createTime`、`updateBy/updateTime`）。`domain/vo` 用于联表查询结果，`dto` 用于请求体。
- `config/`、`filter/`、`security/`、`util/` — Spring Security + JWT 相关配置（见下文）。
- `aspect/` — AOP 操作日志。

领域实体：`Student`、`Teacher`、`Course`、`Score`、`StudentCourse`、`Department`、`Notice`、`SysUser`。MyBatis-Plus 配置了 `map-underscore-to-camel-case`、MySQL 分页拦截器（`MyBatisPlusConfig`），以及 `@MapperScan("com.junjie.mapper")`（主类上也声明了）。`createTime`/`updateTime` 由 `MyMetaObjectHandler` 自动填充。

### 认证与授权（JWT，无状态）

这是需要跨多个文件才能理解的「大图景」：

1. `LoginController`（`/auth/login`）→ `LoginServiceImpl` 通过 `AuthenticationManager` 完成认证并返回 JWT。
2. `JwtUtil` 负责生成/校验 token（HS256）。签名密钥来自 `JwtConfig`，绑定 `application.yml` 中的 `jwt.*` 配置。**密钥必须 ≥ 256 位 / 32 个 ASCII 字符**。
3. `JwtAuthenticationFilter`（`filter/`）在 `UsernamePasswordAuthenticationFilter` 之前执行，提取 `Authorization: Bearer <token>`，加载用户并写入 `SecurityContext`。
4. `UserDetailsServiceImpl` 根据用户名加载 `SysUser` 及其权限/角色；`LoginUser`（`security/`）实现 `UserDetails`。
5. `SecurityConfig` 关闭 CSRF、设置 `SessionCreationPolicy.STATELESS`，并放行静态资源 / Swagger / `/auth/**`；其余请求均需认证。

角色模型：角色来自 `sys_user.role` 单一字段（值有 `admin`、`teacher`、`leader`、`student`）。`LoginUser.getAuthorities()` 中角色会被输出为 `ROLE_<role>`，因此控制器里的 `@PreAuthorize("hasAnyRole('admin','teacher',...)")` 能正常工作。注意 `SysUserMapper.xml` 中的 `selectPermsByUserId` 和 `selectRoleKeysByUserId` 目前都返回同一个 `role` 字段（权限尚未与角色分离）。

数据权限由 `security/DataScopeHelper` 统一解析：根据当前登录用户角色返回 `DataScope`（`teacherId`/`studentId`/`deptId`，admin 三项均为 null 表示不限），Controller 拿到范围后传给 Service。原来散落在各 Controller 的 Mapper 注入与重复解析逻辑已收敛到这里。

### 统一响应（全部采用）

`util/Result<T>` + `util/ResultCode` 定义了标准返回体 `{code, message, data}`（`200/400/401/403/500`）。**所有 Controller 接口一律返回 `Result<T>`**：成功用 `Result.success(data)`，失败用 `Result.error("原因")`。

前端 `request.ts` 拦截器统一解包：`code === 200` 时直接返回 `data`，否则弹错误提示并 reject。因此前端业务代码拿到的永远是纯业务数据，无需再判断 `code`/`success`。

**新增接口的约定**：后端方法签名返回 `Result<业务类型>`（无返回数据用 `Result<Void>`），前端调用后直接使用返回值即可。

异常也统一成 `Result`：未登录(401)/无权限(403) 由 `common/config` 的 `AuthenticationEntryPointImpl`/`AccessDeniedHandlerImpl` 处理；登录失败、参数校验失败及其余异常由 `exception/GlobalExceptionHandler`（`@RestControllerAdvice`）兜底，不向客户端泄露内部细节。

### 操作日志（AOP）

控制器方法上的 `@OperationLog("描述")`（在 `aspect/annotation/`）会触发 `OperationLogAspect`，通过 `@Around` 通知记录 URL、参数、返回结果和耗时。另有独立的 `@Pointcut` 对每个控制器方法前后打日志，但已降为 debug 级别，避免刷屏。

## 前端（`vue/CollegeSystemVue3`）

- `src/utils/request.ts` — 共享 axios 实例，`baseURL: '/api'`。请求拦截器从 `localStorage` 读 token 加 `Authorization: Bearer <token>` 头；响应拦截器统一解包 `Result`（`code === 200` 返回 `data`，否则弹错并 reject）；HTTP 401 清除 token 并跳转 `/login`，403 提示无权限。
- `src/router/index.ts` — 路由以 `/home` 布局为主，含子路由（`dashboard`、`student`、`teacher`、`course`、`score`）；`beforeEach` 守卫把未登录用户重定向到 `/login`。
- `src/api/*.ts` — 各实体的 API 封装。`src/views/*.vue` — 页面。
- `vite.config.ts` 中的开发代理把 `/api` 映射到 `http://127.0.0.1:8080` 并去掉 `/api` 前缀，与 axios 的 `baseURL` 对应。

## 注意事项

- 代码树里存在一些非应用代码：`com.junjie.cycle`（`A`、`B`、`TestCycle`、`cycle.xml`）和 `com.junjie.JDBC` 是遗留的实验代码，未接入应用。
- 后端注释是篇幅较长的中文 Javadoc；修改时请保持一致的注释风格。
- 数据库密码已提交在 `application.yml` 中——它只是本地开发用的已知值，不要当作机密。
