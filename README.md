# 移动公司网上营业厅平台

该项目提供“网上营业厅”核心功能的端到端解决方案：Vue3 + Element Plus 构建用户门户，Spring Cloud Alibaba + Spring Boot + MySQL + Redis 搭建微服务后端，涵盖开户、缴费、维修、投诉、库存与通知模块。

## 仓库结构

```
├── backend                 # Spring Cloud Alibaba 多模块工程
│   ├── pom.xml             # 父 POM 统一依赖管理
│   ├── gateway-service     # 统一网关（API 路由、鉴权、限流扩展位）
│   ├── common-lib          # 公共库（统一返回体、异常、Security 配置）
│   ├── auth-service        # 统一认证 / Token 签发
│   ├── customer-service    # 客户资料与开户
│   ├── billing-service     # 账单与缴费
│   ├── service-request-service # 维修工单
│   ├── complaint-service   # 投诉工单
│   ├── inventory-service   # 备件库存
│   └── notification-service# 通知中心
├── database/schema.sql     # MySQL 建表脚本
└── frontend                # Vue 3 + Vite 前端工程
```

## 后端运行指南

1. **环境准备**
   - JDK 17+
   - Maven 3.9+
   - MySQL 8.x 并执行 `database/schema.sql`
   - Redis 6+
   - Nacos Server 2.x (`localhost:8848`，如有自定义需通过 `NACOS_SERVER` 环境变量覆盖)

2. **配置数据库/Redis**
   - 默认账号密码 `root/root`，如有修改请在对应 `application.yml` 中调整。
   - `customer/billing/service-request/complaint/inventory/notification` 六个服务已经接入 MyBatis-Plus 并指向 `database/schema.sql` 中的表结构，可直接写入/查询 MySQL；如需自定义字段，保持数据库与实体同步即可。
   - `auth_user` 表用于存储登录账号，支持注册/登录以及角色信息，所有业务接口（除 `/auth/login`、`/auth/register`）均要求携带 JWT。

3. **启动顺序（示例）**
   ```bash
   cd backend
   mvn -pl common-lib install
   mvn -pl gateway-service spring-boot:run
   mvn -pl auth-service spring-boot:run
   mvn -pl customer-service spring-boot:run
   mvn -pl billing-service spring-boot:run
   mvn -pl service-request-service spring-boot:run
   mvn -pl complaint-service spring-boot:run
   mvn -pl inventory-service spring-boot:run
   mvn -pl notification-service spring-boot:run
   ```
   > 在开发阶段可以按需启动模块，所有接口均通过 `gateway-service` 暴露 `/api/*` 路由。

4. **接口访问**
   - 通过 API 网关：`http://localhost:8080/api/{module}/...`
   - 也可直接访问各服务自带端口（9001~9007）进行调试。

5. **核心接口快速体验**
   - 开户：`curl -X POST http://localhost:8080/api/customer/accounts -H 'Content-Type: application/json' -d '{"customerName":"张三","idNumber":"4401","planCode":"5G-PLUS","contactNumber":"13800000000"}'`
   - 查询账户：`curl http://localhost:8080/api/customer/accounts/1`
   - 缴费：`curl -X POST http://localhost:8080/api/billing/payments -H 'Content-Type: application/json' -d '{"accountId":1,"channel":"ALIPAY","amount":99.00}'`
   - 维修/投诉/库存/通知接口结构与上类似，可通过 `/api/service-requests`, `/api/complaints`, `/api/inventory/items`, `/api/notifications` 调用。
   - 认证：`curl -X POST http://localhost:8080/api/auth/register -H 'Content-Type: application/json' -d '{"username":"demo","email":"demo@test.com","password":"123456"}'`，再通过 `/api/auth/login` 获取 `token` 并携带 `Authorization: Bearer <token>` 访问其它接口。

6. **下一步开发建议**
   - 在 `auth-service` 中实现 JWT 鉴权，与 Gateway 共享 Token 解析逻辑并落地角色权限。
   - 丰富微服务之间的调用链（例如维修模块查询库存、账单完成后推送通知），必要时引入消息队列实现异步解耦。
   - 为关键接口补充单元 / 集成测试和 Postman 集合，确保数据库读写与异常路径覆盖；长期可加上 Docker Compose 实现一键启动。

## 前端运行指南

1. **环境准备**：Node.js 18+、pnpm/npm/yarn。
2. **安装依赖并启动**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```
3. **访问地址**：`http://localhost:5173`，已通过 Vite 代理将 `/api` 转发到 `http://localhost:8080` 网关。
4. **可选类型检查**：如需本地 TypeScript 校验，运行 `npm run type-check`（容器构建默认只执行 `vite build`）。
5. **登录流程**：首次使用可在登录页点击“注册”按钮（或直接调用 `/api/auth/register`）创建账号；成功登录后可在“账户/缴费/维修/投诉”页面发起实际业务请求，所有 API 调用会自动附带 JWT。

## Docker 部署方案（进阶）

1. **依赖准备**：安装 Docker 20+ 与 Docker Compose（v2 推荐）。
2. **预编译后端**：在宿主机执行 `./docker/build-all.sh`（Windows cmd 可用 `bash docker/build-all.sh`），脚本会先运行 `mvn -f backend/pom.xml clean package -DskipTests`，然后自动 `docker compose build`。
3. **一键启动**
   ```bash
   docker compose up --build
   ```
   该命令会依次拉起 MySQL、Redis、Nacos、网关、各微服务以及前端 Nginx 容器，数据库会根据 `database/schema.sql` 初始化；服务之间已通过内部网络互联。
4. **访问入口**
   - API 网关：`http://localhost:8080`
   - 前端门户：`http://localhost:5173`（Nginx 容器通过 `/api` 反向代理网关）
   - Nacos 控制台：`http://localhost:8848/nacos`
5. **常用命令**
   - 停止并移除：`docker compose down`
   - 后台运行：`docker compose up --build -d`
   - 查看日志：`docker compose logs -f customer-service`
6. **自定义参数**：若需调整数据库口令、JVM 内存等，可编辑 `docker-compose.yml` 中对应服务的 `environment`，或在运行时追加 `SPRING_DATASOURCE_PASSWORD`、`JAVA_OPTS`、`APP_JWT_SECRET` 等环境变量（JWT 秘钥默认 `mobile-company-secret`，建议在生产环境覆盖）。

## 业务流程概览

- 客户在前端进行注册/登录、开户、缴费、提交维修或投诉请求。
- 前端通过 Axios -> API 网关 -> 各微服务；微服务之间可通过 OpenFeign / HTTP 调用共享能力（如维修工单查询库存、投诉查询客户信息）。
- `notification-service` 负责统一消息推送，可在业务处理完成后由各服务调用；`inventory-service` 向维修模块提供备件接口。

## 进一步工作

- 按 `database/schema.sql` 设计实体、Mapper、Service，实现真实数据库读写。
- 为网关增加 JWT 鉴权、限流、灰度策略，逐步引入 Sentinel / Sleuth / Zipkin 观察能力。
- 编写 Postman / Thunder Client 集合，覆盖开户 -> 缴费 -> 工单 -> 通知的核心链路。
- 构建 Docker Compose / K8s 配置统一部署，并输出运维手册（Nacos、Redis、MySQL、服务启动顺序等）。
