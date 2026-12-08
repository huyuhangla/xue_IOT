# xue_IOT — 博客协作平台后端

面向多用户的知识库与博客协作后端系统，支持文章管理、分类标签、评论互动与 JWT 身份认证。

## 技术栈

| 组件 | 版本 | 说明 |
|------|------|------|
| Java | 25 | 运行时 |
| Spring Boot | 4.1.2 | Web 框架 |
| MyBatis (mybatis-spring-boot-starter) | 5.11.2 | ORM，注解 + 动态 SQL |
| MySQL | 8.0+ | 主数据库，HikariCP 连接池（Boot 默认） |
| jjwt (api/impl/jackson) | 0.13.0 | JWT 签发与校验（HS256） |
| Jakarta Validation | Boot 托管 | @Valid 参数校验 |
| Lombok | Boot 托管 | 消除 POJO 样板代码 |
| springdoc-openapi (webmvc-ui) | 3.1.1 | Swagger 3 自动接口文档 |
| Maven | Wrapper（mvnw） | 构建工具 |

## 项目架构

请求流转：**Client → 拦截器(Logininterceptor, JWT 校验) → Controller(参数绑定/@Valid) → Service(业务逻辑/@Transactional) → Mapper(DAO, MyBatis) → MySQL**

```mermaid
flowchart LR
    C[客户端] --> I["拦截器<br/>JWT 身份校验"]
    I --> Ctl["Controller<br/>参数校验 / Result 封装"]
    Ctl --> Svc["Service<br/>业务逻辑 / 事务管理"]
    Svc --> M["Mapper<br/>MyBatis 数据访问"]
    M --> DB[(MySQL)]
    GE["GlobalExceptionHandler"] -.捕获.-> Svc
    GE -.捕获.-> Ctl
```

分层职责与目录结构：

```
src/main/java/org/xue/xue_iot/
├── Controller/      # 接收请求、参数校验、统一 Result 返回
├── Service/Impl/    # 核心业务逻辑（事务管理在此层）
├── Mapper/          # 数据访问层（DAO，MyBatis）
├── pojo/            # 实体类 / 请求 DTO / Result / ErrorCode
├── config/          # 配置类（webConfig 拦截器注册、OpenApiConfig Swagger）
├── interceptors/    # JWT 登录拦截中间件
├── utils/           # 工具类（JWTutil、MD5Util、PermissionUtil）
└── Exception/       # BusinessException + 全局异常处理器
src/main/resources/
├── application.yaml # 应用配置（端口、数据源、JWT、springdoc）
└── mapper/          # MyBatis XML 映射
database/
├── schema.sql       # 建表脚本（含索引、外键约束）
└── ER.md            # ER 图（Mermaid，IDEA 预览或 GitHub 直接渲染）
```

## 环境要求

- JDK 25+
- MySQL 8.0+
- Maven 3.9+

## 启动步骤
> 以下命令请在**项目根目录**下执行（应用从工作目录加载 `.env`）
```bash
# 1. 克隆仓库
git clone https://github.com/huyuhangla/xue_IOT.git
cd xue_IOT

# 2. 初始化数据库（创建库并建表）
mysql -u root -p < database/schema.sql

# 3. 配置环境变量（参考模板）
cp .env.example .env    # 编辑 .env 填入真实的 DB_URL / DB_USERNAME / DB_PASSWORD / JWT_SECRET

# 4. 启动项目
./mvnw spring-boot:run  # Windows: .\mvnw.cmd spring-boot:run
```

服务默认运行在 `http://localhost:8080/iot`。

## 环境变量配置

| 变量 | 说明 | 示例 |
|------|------|------|
| `DB_URL` | JDBC 连接地址 | `jdbc:mysql://localhost:3306/iot?useSSL=false&...` |
| `DB_USERNAME` | 数据库用户名 | `root` |
| `DB_PASSWORD` | 数据库密码 | - |
| `JWT_SECRET` | JWT 签名密钥（HS256，长度 ≥ 32 字节） | - |
# 编辑 .env，至少填写 DB_USERNAME / DB_PASSWORD / JWT_SECRET（≥32 字节随机串）
# 验证启动成功
curl http://localhost:8080/iot/api/v1/health   # 预期返回 code=0、状态 UP
## API 文档

- **Swagger UI（推荐，可交互调试）**：`http://localhost:8080/iot/swagger-ui.html`
- **OpenAPI JSON**：`http://localhost:8080/iot/api-docs`
- **OpenAPI YAML**：`http://localhost:8080/iot/api-docs.yaml`

在 Swagger UI 右上角 **Authorize** 中填入登录接口返回的 token，即可调试全部受保护接口。

### 错误码规范

| code | 含义 |
|------|------|
| 0 | 成功 |
| 40001 | 参数校验失败 / 资源冲突 |
| 40100 | 未登录 / Token 无效或过期 |
| 40300 | 无权限操作 |
| 50000 | 服务器内部错误 |

## 数据库设计

- 建表脚本：[database/schema.sql](database/schema.sql)（含索引与外键约束）
- ER 图：[database/ER.md](database/ER.md)（Mermaid erDiagram，可用 IDEA Markdown 预览或 [mermaid.live](https://mermaid.live) 渲染）

共 7 张表：`user`、`article`、`category`、`tag`、`comment`、`article_tag`、`article_category`。
文章与分类、文章与标签均为多对多关系，通过中间关联表维护；删除均依赖外键级联（ON DELETE CASCADE）保证一致性。
