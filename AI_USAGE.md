# AI_USAGE — AI 辅助开发使用说明

## 二、使用的 AI 工具

| 工具 | 用途 |
|------|------|
| Qoder（AI 编程助手，集成于 IntelliJ IDEA） | 报错排查、方案讨论、代码审查、文档辅助 |

## 三、AI 的具体使用场景

### 1. 排查报错与调试
- 定位 `MyBatis` 多参数方法占位符需带对象名前缀的问题。
- 排查拦截器中设置非法 HTTP 状态码导致客户端收不到响应的问题。
- 除了自己对接口进行测试之外还使用ai对项目的所有接口进行了一遍排查

### 2. 架构与规范性讨论
- 讨论并确立「所有接口返回值统一使用 `Result<T>` 封装」的规范。
- 探讨 `@Transactional` 下 `return` 不会触发回滚、必须抛出 `BusinessException` 的事务策略，并据此设计全局异常处理器 `GlobalExceptionHandler`。
- 评审文章与分类/标签「多对多」中间表（`article_tag`、`article_category`）的设计与 `ON DELETE CASCADE` 维护原则。

### 3. 文档的编写
- 辅助核对 `schema.sql` 建表脚本与数据库实际结构的一致性。
- 生成数据库 ER 图（`database/ER.md`、`database/ER.puml`），并修正 Mermaid 语法。
- 协助梳理 `README.md` 的技术栈、架构图、启动步骤与 API 说明章节。

## 四、AI 未参与的部分

- 所有 `Controller / Service / Mapper` 的核心业务代码编写。
- JWT 认证、权限校验（`PermissionUtil`）、密码加密（`MD5Util`）等安全相关逻辑。
- Git 提交历史与每一次改动的决策。