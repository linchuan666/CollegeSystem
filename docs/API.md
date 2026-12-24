# 接口清单

## 通用约定

- 默认地址：`http://localhost:8080`；`dev` profile 为 `http://localhost:8081/dev-api`。
- 除登录接口外，请求需携带请求头：

```http
Authorization: Bearer <token>
```

- 所有接口统一返回 `Result<T>`：

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

- 状态码：`200` 成功、`400` 参数校验失败、`401` 未登录/Token 过期、`403` 无权限、`500` 服务端错误。
- 在线文档：`/doc.html`（Knife4j / OpenAPI 3）。
- 数据权限由 `DataScopeHelper` 按角色统一解析；Controller 不直接注入 Mapper 做权限判断。

## 认证接口

| 方法 | 路径 | 说明 | 权限 |
|---|---|---|---|
| POST | `/auth/login` | 用户登录，返回 `LoginResponseVo`（用户信息 + JWT） | 匿名 |
| POST | `/auth/logout` | 用户登出，清理当前登录上下文 | 匿名 / 按 SecurityConfig 放行 |

登录请求体：

```json
{
  "username": "admin",
  "password": "******"
}
```

登录成功响应中的 `data`：

```json
{
  "userId": 1,
  "username": "admin",
  "realName": "管理员",
  "phone": "13800000000",
  "email": "admin@example.com",
  "teacherId": null,
  "studentId": null,
  "deptId": null,
  "roles": ["admin"],
  "permissions": ["user:read"],
  "token": "<jwt>"
}
```

## 学生接口

基础路径：`/school/student`

| 方法 | 路径 | 说明 | 允许角色 |
|---|---|---|---|
| GET | `/{id}` | 根据 ID 查询学生 | admin / teacher / leader / student |
| GET | `/list` | 分页查询学生列表 | admin / teacher / leader |
| POST | `/` | 新增学生 | admin / teacher / leader |
| PUT | `/` | 修改学生信息 | admin / teacher / leader |
| DELETE | `/{id}` | 删除学生 | admin |

## 教师接口

基础路径：`/school/teacher`

| 方法 | 路径 | 说明 | 允许角色 |
|---|---|---|---|
| GET | `/{id}` | 根据 ID 查询教师 | admin / teacher / leader / student |
| GET | `/list` | 分页查询教师列表 | admin / leader |
| POST | `/` | 新增教师 | admin / teacher / leader |
| PUT | `/` | 修改教师信息 | admin / teacher / leader |
| DELETE | `/{id}` | 删除教师 | admin |

## 课程接口

基础路径：`/school/course`

| 方法 | 路径 | 说明 | 允许角色 |
|---|---|---|---|
| GET | `/list` | 分页查询课程列表 | admin / teacher / student / leader |

## 成绩接口

基础路径：`/school/score`

| 方法 | 路径 | 说明 | 允许角色 |
|---|---|---|---|
| GET | `/list` | 分页查询成绩列表 | admin / teacher / student / leader |
| PUT | `/` | 修改学生成绩 | admin / teacher / leader |
| GET | `/stats` | 成绩统计 | admin / teacher / leader |
| GET | `/teacher-stats` | 教师整体成绩统计 | admin / teacher / leader |

## 角色说明

角色来自 `sys_user.role` 字段：

| 角色 | 含义 |
|---|---|
| `admin` | 管理员，可访问全部接口 |
| `teacher` | 教师，可查看/维护学生、教师、课程、成绩相关数据（按数据权限过滤） |
| `leader` | 学院领导，按院系范围查看数据 |
| `student` | 学生，仅可查看与自身相关的数据 |

> 说明：以上接口路径为 Controller 上的相对路径；实际访问时需加上当前 profile 的 `server.servlet.context-path`（默认 profile 为空，dev 为 `/dev-api`，pro 为 `/pro-api`，test 为 `/test-api`）。
