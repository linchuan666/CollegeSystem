# 高校管理系统（CollegeSystem）

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.13-brightgreen)
![MyBatis-Plus](https://img.shields.io/badge/MyBatis--Plus-3.5.3.1-blue)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1)
![Vue](https://img.shields.io/badge/Vue-3.5-42b883)
![Vite](https://img.shields.io/badge/Vite-8-646CFF)

高校学生 / 教师 / 课程 / 成绩管理系统。后端基于 Spring Boot + MyBatis-Plus + Spring Security（JWT），前端基于 Vue 3 + TypeScript + Vite + Element Plus。

## 功能概览

| 模块 | 说明 |
|---|---|
| 登录认证 | Spring Security + JWT 无状态认证，`POST /auth/login` 获取 Token |
| 学生管理 | 学生信息增删改查、分页与条件查询 |
| 教师管理 | 教师信息增删改查、分页与条件查询 |
| 课程管理 | 课程信息增删改查 |
| 成绩管理 | 成绩录入、查询、统计，复杂 SQL 写在 MyBatis XML 中 |
| 数据权限 | `DataScopeHelper` 按角色解析数据范围（admin / teacher / leader / student） |
| 统一响应 | 所有接口统一返回 `Result<T>`：`{ code, message, data }` |
| 异常处理 | `GlobalExceptionHandler` 统一处理参数校验、业务异常，避免泄露内部细节 |
| 操作日志 | AOP 切面记录控制器方法调用参数、返回值与耗时 |
| API 文档 | Knife4j / OpenAPI 3，访问 `/doc.html` |

## 技术栈

| 层次 | 技术 |
|---|---|
| 后端 | Java 17、Spring Boot 2.6.13、Spring Security、JJWT 0.11.5 |
| 持久层 | MyBatis-Plus 3.5.3.1、MySQL 8、XML Mapper |
| 文档 | Knife4j OpenAPI 3、Swagger Annotations |
| 前端 | Vue 3.5、TypeScript、Vite 8、Element Plus、Vue Router、Axios |
| 构建 | Maven 3.9+、Node.js `^22.18.0` 或 `>=24.12.0` |

## 目录结构

```text
CollegeSystem/
├── src/main/java/com/junjie/
│   ├── SpringconfigApplication.java   # 启动类
│   ├── controller/School/             # 登录、学生、教师、课程、成绩接口
│   ├── service/ + service/impl/       # 业务接口与实现（继承 MyBatis-Plus IService/ServiceImpl）
│   ├── mapper/                        # MyBatis-Plus Mapper
│   ├── domain/po|vo|dto/              # 实体、响应 VO、请求 DTO
│   ├── config/                        # Spring Security、MyBatis-Plus、Web 等配置
│   ├── filter/                        # JwtAuthenticationFilter
│   ├── security/                      # LoginUser、DataScope、DataScopeHelper
│   ├── aspect/                        # 操作日志 AOP
│   ├── exception/                     # 全局异常处理器
│   └── util/                          # Result、JwtUtil 等
├── src/main/resources/
│   ├── application.yml                # 默认配置（MySQL、JWT）
│   ├── application-dev.yml            # dev：8081，上下文 /dev-api
│   ├── application-pro.yml            # pro：8083，上下文 /pro-api
│   ├── application-test.yml           # test：8084，上下文 /test-api
│   └── mapper/*.xml                   # 自定义 SQL
├── src/test/                          # 测试（部分需要本地 MySQL）
├── vue/CollegeSystemVue3/             # 真正的前端工程
├── pom.xml
├── CHANGELOG.md                       # 开发日志
└── CLAUDE.md                          # 面向 Claude Code 的开发说明
```

> 根目录下的 `frontend/` 是历史遗留的废弃空壳，实际前端在 `vue/CollegeSystemVue3/`。
> `target/`、`.idea/`、`node_modules/`、`dist/` 等构建 / IDE 产物已在 `.gitignore` 中忽略，不再纳入版本库。

## 快速开始

### 1. 环境准备

- JDK 17+
- Maven 3.8+
- MySQL 8+
- Node.js `^22.18.0` 或 `>=24.12.0`

### 2. 数据库

在本地 MySQL 创建 `collegesystem` 数据库，并按 `domain/po` 中的实体准备 `sys_user`、`student`、`teacher`、`course`、`score` 等表。

> 仓库目前**不包含初始化 SQL**，需要复用已有的本地数据库或自行建表。数据库连接配置在 `src/main/resources/application.yml`。

### 3. 启动后端

在仓库根目录执行：

```bash
mvn spring-boot:run
```

默认使用 `application.yml`，监听 `http://localhost:8080`。启动后可访问 Knife4j 文档：

```text
http://localhost:8080/doc.html
```

其他 profile：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev   # 8081 / dev-api
mvn spring-boot:run -Dspring-boot.run.profiles=pro   # 8083 / pro-api
mvn spring-boot:run -Dspring-boot.run.profiles=test  # 8084 / test-api
```

### 4. 启动前端

```bash
cd vue/CollegeSystemVue3
npm install
npm run dev
```

浏览器打开 `http://localhost:5173`。Vite 会把 `/api` 代理到 `http://127.0.0.1:8080` 并去掉 `/api` 前缀，与前端 axios 的 `baseURL: '/api'` 对应。

其他前端命令：

```bash
npm run build        # 类型检查 + 生产构建
npm run type-check   # 仅 vue-tsc 类型检查
npm run preview      # 预览生产构建
```

## 接口约定

### 统一响应

所有 Controller 返回 `Result<T>`：

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {}
}
```

- 成功：`Result.success(...)`
- 失败：`Result.error("原因")` 或由全局异常处理器统一转换为 `Result`
- 状态码定义在 `util/ResultCode`：`200 / 400 / 401 / 403 / 500`

### 登录与认证

1. `POST /auth/login` 提交用户名、密码，返回 `Result<LoginResponseVo>`（包含用户信息和 JWT Token）。
2. 后续请求携带请求头：

```http
Authorization: Bearer <token>
```

3. `JwtAuthenticationFilter` 解析 Token 并写入 `SecurityContext`；角色来自 `sys_user.role`（`admin`、`teacher`、`leader`、`student`），映射为 `ROLE_<role>`。

完整接口清单见 [docs/API.md](docs/API.md)。

## 开发说明

- 新增 Controller 方法统一返回 `Result<T>`。
- 数据权限统一通过 `DataScopeHelper` 解析，Controller 不直接注入 Mapper 做权限判断。
- 自定义 SQL 写在 `src/main/resources/mapper/*.xml`。
- 修改代码时保持与现有中文 Javadoc 风格一致。
- `application.yml` 中包含本地开发用的数据库口令与 JWT 密钥；生产环境请通过环境变量或外部配置替换，不要提交真实凭据。

## 测试

```bash
mvn test
```

不依赖数据库的纯单元测试：

```bash
mvn -Dtest=ResultTest,LoginResponseVoTest test
```

> `ScoreMapperTest` 使用 `@SpringBootTest` 且依赖本地 MySQL 数据库，运行前请确保数据库可用；不连数据库时建议使用 `mvn -DskipTests compile` 做编译检查。

## 开发日志

历史迭代记录见 [CHANGELOG.md](CHANGELOG.md)。
