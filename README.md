# take-out

> 基于 Spring Boot 的外卖点餐系统后端项目，包含管理端与用户端接口，实现员工管理、分类管理、菜品管理、购物车、用户下单、订单支付、文件上传、JWT 鉴权、Redis 缓存等核心功能。

本项目是一个典型的外卖业务后端系统，采用 Maven 多模块结构进行组织，整体分为公共模块、实体对象模块和服务端模块。项目适合作为 Java 后端开发、Spring Boot 项目实践、RESTful 接口设计、MyBatis 持久层开发、JWT 登录认证、Redis 缓存和外卖业务流程学习案例。

---

## 目录

* [项目简介](#项目简介)
* [功能模块](#功能模块)
* [技术栈](#技术栈)
* [系统架构](#系统架构)
* [项目结构](#项目结构)
* [环境要求](#环境要求)
* [快速开始](#快速开始)
* [配置说明](#配置说明)
* [接口说明](#接口说明)
* [核心业务流程](#核心业务流程)
* [安全建议](#安全建议)
* [后续优化方向](#后续优化方向)

---

## 项目简介

`take-out` 是一个外卖点餐系统后端项目，主要面向两类用户：

* **管理端**：商家或后台管理员使用，用于维护员工、分类、菜品、图片资源等基础数据；
* **用户端**：消费者使用，用于微信登录、浏览菜品、加入购物车、提交订单和订单支付。

系统以 Spring Boot 为基础，使用 MyBatis 访问 MySQL 数据库，使用 Redis 做缓存，使用 JWT 实现登录认证，使用 Knife4j 生成接口文档，并集成阿里云 OSS 实现图片上传能力。

---

## 功能模块

### 1. 管理端功能

#### 员工管理

* 员工登录；
* 员工退出；
* 新增员工；
* 员工分页查询；
* 启用 / 禁用员工账号；
* 根据 ID 查询员工；
* 编辑员工信息。

#### 分类管理

* 新增分类；
* 分类分页查询；
* 根据类型查询分类；
* 修改分类；
* 删除分类；
* 启用 / 禁用分类。

#### 菜品管理

* 新增菜品；
* 菜品分页查询；
* 根据 ID 查询菜品；
* 修改菜品；
* 批量删除菜品；
* 菜品起售 / 停售；
* 根据分类查询菜品；
* 菜品缓存更新。

#### 通用接口

* 图片上传；
* 阿里云 OSS 文件存储。

---

### 2. 用户端功能

#### 用户登录

* 支持用户端登录；
* 登录成功后返回 JWT Token；
* 后续用户端请求通过 Token 鉴权。

#### 菜品浏览

* 根据分类查询菜品；
* 查询菜品及口味信息；
* 使用 Redis 缓存提升查询效率。

#### 购物车

* 添加购物车；
* 查看购物车；
* 减少购物车商品数量；
* 清空购物车。

#### 订单功能

* 用户下单；
* 订单支付；
* 返回订单提交结果和支付相关结果。

---

## 技术栈

| 分类        | 技术                                  |
| --------- | ----------------------------------- |
| 开发语言      | Java                                |
| 后端框架      | Spring Boot 2.7.3                   |
| Web 框架    | Spring MVC                          |
| 持久层       | MyBatis                             |
| 数据库       | MySQL                               |
| 数据库连接池    | Druid                               |
| 缓存        | Redis、Spring Cache                  |
| 接口文档      | Knife4j / Swagger                   |
| 登录认证      | JWT                                 |
| 文件存储      | 阿里云 OSS                             |
| 分页插件      | PageHelper                          |
| 工具库       | Lombok、Fastjson、Apache Commons Lang |
| Excel 处理  | Apache POI                          |
| WebSocket | Spring WebSocket                    |
| 支付相关      | WeChat Pay API v3 Client            |
| 构建工具      | Maven                               |

---

## 系统架构

```text
用户端 / 管理端前端
        |
        | HTTP / RESTful API
        v
Spring Boot Controller
        |
        v
Service 业务层
        |
        v
Mapper 持久层
        |
        v
MySQL 数据库

同时：

Controller / Service
        |
        |-- JWT：登录认证与用户身份识别
        |-- Redis：菜品缓存、业务缓存
        |-- 阿里云 OSS：图片上传与访问
        |-- Knife4j：接口文档与调试
```

整体分层：

```text
Controller 层：接收请求，参数校验，返回统一结果
Service 层：处理业务逻辑，例如登录、菜品维护、购物车、下单等
Mapper 层：通过 MyBatis 操作数据库
Common 层：封装通用工具类、常量、异常、上下文等
Pojo 层：封装 Entity、DTO、VO 等数据对象
```

---

## 项目结构

```text
take-out/
├── pom.xml                    # 父工程 Maven 配置
├── .gitignore
├── sky-common/                # 公共模块
│   ├── pom.xml
│   └── src/main/java/com/sky
│       ├── constant           # 常量类
│       ├── context            # 当前线程上下文，例如当前用户 ID
│       ├── exception          # 自定义异常
│       ├── json               # JSON 处理
│       ├── properties         # 配置属性类
│       ├── result             # 统一返回结果
│       └── utils              # 工具类，如 JWT、OSS 等
├── sky-pojo/                  # 实体对象模块
│   ├── pom.xml
│   └── src/main/java/com/sky
│       ├── dto                # 请求参数对象
│       ├── entity             # 数据库实体类
│       └── vo                 # 返回视图对象
└── sky-server/                # 服务端模块
    ├── pom.xml
    └── src/main
        ├── java/com/sky
        │   ├── SkyApplication.java
        │   ├── annotation     # 自定义注解
        │   ├── aspect         # AOP 切面
        │   ├── config         # Web、Swagger、Redis 等配置
        │   ├── controller     # 管理端 / 用户端接口
        │   ├── handler        # 全局异常处理器
        │   ├── interceptor    # JWT 拦截器
        │   ├── mapper         # MyBatis Mapper 接口
        │   ├── service        # 业务接口与实现
        │   └── task           # 定时任务，可扩展
        └── resources
            ├── application.yml
            ├── application-dev.yml
            └── mapper         # MyBatis XML 映射文件
```

---

## 环境要求

请先准备以下环境：

* JDK 8+ 或 JDK 17；
* Maven 3.6+；
* MySQL 5.7+ / 8.x；
* Redis 5+；
* IntelliJ IDEA；
* Apifox / Postman，可选；
* Nginx，可选，用于前后端联调和反向代理。

---

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/JasperChenJH/take-out.git
cd take-out
```

### 2. 创建数据库

进入 MySQL 后创建数据库：

```sql
CREATE DATABASE sky_take_out DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

如果项目中有 SQL 初始化脚本，请导入对应脚本：

```bash
mysql -u root -p sky_take_out < sky_take_out.sql
```

如果仓库中没有 SQL 文件，需要根据实体类和 Mapper 自行创建表结构，或补充课程项目提供的数据库初始化脚本。

### 3. 启动 Redis

本地启动 Redis：

```bash
redis-server
```

Windows 用户可以使用 Redis for Windows、Docker 或 WSL 启动 Redis。

### 4. 修改配置文件

建议不要直接在 `application-dev.yml` 中写明文密码和密钥，可以使用环境变量：

```yaml
sky:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    host: ${MYSQL_HOST:localhost}
    port: ${MYSQL_PORT:3306}
    database: ${MYSQL_DATABASE:sky_take_out}
    username: ${MYSQL_USERNAME:root}
    password: ${MYSQL_PASSWORD:root}

  redis:
    host: ${REDIS_HOST:localhost}
    port: ${REDIS_PORT:6379}
    password: ${REDIS_PASSWORD:}
    database: ${REDIS_DATABASE:10}

  alioss:
    endpoint: ${ALIOSS_ENDPOINT:}
    access-key-id: ${ALIOSS_ACCESS_KEY_ID:}
    access-key-secret: ${ALIOSS_ACCESS_KEY_SECRET:}
    bucket-name: ${ALIOSS_BUCKET_NAME:}

  wechat:
    appid: ${WECHAT_APPID:}
    secret: ${WECHAT_SECRET:}
```

### 5. 配置环境变量

Linux / macOS：

```bash
export MYSQL_HOST=localhost
export MYSQL_PORT=3306
export MYSQL_DATABASE=sky_take_out
export MYSQL_USERNAME=root
export MYSQL_PASSWORD=你的数据库密码

export REDIS_HOST=localhost
export REDIS_PORT=6379
export REDIS_PASSWORD=
export REDIS_DATABASE=10

export ALIOSS_ENDPOINT=你的OSS地域节点
export ALIOSS_ACCESS_KEY_ID=你的AccessKeyId
export ALIOSS_ACCESS_KEY_SECRET=你的AccessKeySecret
export ALIOSS_BUCKET_NAME=你的Bucket名称

export WECHAT_APPID=你的微信小程序appid
export WECHAT_SECRET=你的微信小程序secret
```

Windows PowerShell：

```powershell
$env:MYSQL_HOST="localhost"
$env:MYSQL_PORT="3306"
$env:MYSQL_DATABASE="sky_take_out"
$env:MYSQL_USERNAME="root"
$env:MYSQL_PASSWORD="你的数据库密码"

$env:REDIS_HOST="localhost"
$env:REDIS_PORT="6379"
$env:REDIS_PASSWORD=""
$env:REDIS_DATABASE="10"

$env:ALIOSS_ENDPOINT="你的OSS地域节点"
$env:ALIOSS_ACCESS_KEY_ID="你的AccessKeyId"
$env:ALIOSS_ACCESS_KEY_SECRET="你的AccessKeySecret"
$env:ALIOSS_BUCKET_NAME="你的Bucket名称"

$env:WECHAT_APPID="你的微信小程序appid"
$env:WECHAT_SECRET="你的微信小程序secret"
```

### 6. 编译项目

```bash
mvn clean package
```

### 7. 启动项目

方式一：在 IDEA 中运行：

```text
sky-server/src/main/java/com/sky/SkyApplication.java
```

方式二：使用 Maven 启动：

```bash
mvn -pl sky-server spring-boot:run
```

方式三：运行 jar 包：

```bash
java -jar sky-server/target/sky-server-1.0-SNAPSHOT.jar
```

项目默认端口：

```text
http://localhost:8080
```

---

## 配置说明

### 主配置文件

```text
sky-server/src/main/resources/application.yml
```

主要包含：

* 服务端口；
* Spring Profile；
* Druid 数据源；
* Redis 配置；
* MyBatis Mapper 配置；
* 日志级别；
* JWT 配置；
* 阿里云 OSS 配置；
* 微信小程序配置。

### 开发环境配置

```text
sky-server/src/main/resources/application-dev.yml
```

建议该文件只保留开发环境示例，不要提交真实密码、AccessKey、微信密钥等敏感信息。

### MyBatis 配置

项目通过以下配置开启下划线到驼峰命名转换：

```yaml
mybatis:
  configuration:
    map-underscore-to-camel-case: true
```

例如数据库字段：

```text
create_time
```

可以自动映射到 Java 属性：

```text
createTime
```

---

## 接口说明

项目集成 Knife4j / Swagger，启动后可访问：

```text
http://localhost:8080/doc.html
```

### 管理端接口示例

| 模块 | 请求方式   | 路径                                | 说明         |
| -- | ------ | --------------------------------- | ---------- |
| 员工 | POST   | `/admin/employee/login`           | 员工登录       |
| 员工 | POST   | `/admin/employee/logout`          | 员工退出       |
| 员工 | POST   | `/admin/employee`                 | 新增员工       |
| 员工 | GET    | `/admin/employee/page`            | 员工分页查询     |
| 员工 | POST   | `/admin/employee/status/{status}` | 启用 / 禁用员工  |
| 员工 | GET    | `/admin/employee/{id}`            | 根据 ID 查询员工 |
| 员工 | PUT    | `/admin/employee`                 | 编辑员工       |
| 分类 | GET    | `/admin/category/page`            | 分类分页查询     |
| 分类 | POST   | `/admin/category`                 | 新增分类       |
| 分类 | PUT    | `/admin/category`                 | 修改分类       |
| 分类 | DELETE | `/admin/category`                 | 删除分类       |
| 分类 | GET    | `/admin/category/list`            | 根据类型查询分类   |
| 菜品 | POST   | `/admin/dish`                     | 新增菜品       |
| 菜品 | GET    | `/admin/dish/page`                | 菜品分页查询     |
| 菜品 | DELETE | `/admin/dish`                     | 菜品批量删除     |
| 菜品 | POST   | `/admin/dish/status/{status}`     | 菜品起售 / 停售  |
| 菜品 | GET    | `/admin/dish/{id}`                | 根据 ID 查询菜品 |
| 菜品 | PUT    | `/admin/dish`                     | 修改菜品       |
| 通用 | POST   | `/admin/common/upload`            | 文件上传       |

### 用户端接口示例

| 模块  | 请求方式   | 路径                         | 说明         |
| --- | ------ | -------------------------- | ---------- |
| 用户  | POST   | `/user/user/login`         | 用户登录       |
| 菜品  | GET    | `/user/dish/list`          | 根据分类查询菜品   |
| 购物车 | POST   | `/user/shoppingCart/add`   | 添加购物车      |
| 购物车 | GET    | `/user/shoppingCart/list`  | 查看购物车      |
| 购物车 | POST   | `/user/shoppingCart/sub`   | 删除购物车中一个商品 |
| 购物车 | DELETE | `/user/shoppingCart/clean` | 清空购物车      |
| 订单  | POST   | `/user/order/submit`       | 用户下单       |
| 订单  | PUT    | `/user/order/payment`      | 订单支付       |

---

## 核心业务流程

### 管理端登录流程

```text
管理员输入用户名和密码
        |
        v
/admin/employee/login
        |
        v
EmployeeService 校验账号密码
        |
        v
生成 JWT Token
        |
        v
返回员工信息和 token
```

### 用户下单流程

```text
用户浏览菜品
        |
        v
加入购物车
        |
        v
提交订单
        |
        v
生成订单记录和订单明细
        |
        v
清空购物车
        |
        v
返回订单提交结果
```

### 菜品缓存流程

```text
用户查询某分类下菜品
        |
        v
优先查询 Redis 缓存
        |
        |-- 命中：直接返回
        |
        |-- 未命中：查询 MySQL
                     |
                     v
              写入 Redis 缓存
                     |
                     v
                  返回结果
```

当管理端新增、修改、删除、起售或停售菜品时，系统会清理相关菜品缓存，避免用户端读取到旧数据。

---

## 安全建议

当前项目涉及数据库密码、Redis 密码、阿里云 OSS AccessKey、微信小程序 AppId / Secret 等敏感配置。生产或公开仓库中建议：

1. 不要将真实密钥提交到 GitHub；
2. 使用环境变量或配置中心读取敏感配置；
3. 将真实配置文件加入 `.gitignore`；
4. 提供 `application-example.yml` 作为示例配置；
5. 如果密钥已经提交到公开仓库，应立即在对应平台重置密钥；
6. JWT 密钥不要使用简单字符串，应改为更复杂的随机字符串；
7. 数据库账号不要使用 root 账号直连生产库；
8. 文件上传接口应限制文件类型和文件大小，避免恶意文件上传。

推荐 `.gitignore` 增加：

```gitignore
# local config
application-dev.yml
application-local.yml
.env
*.env

# build output
target/

# IDE
.idea/
*.iml
.vscode/

# logs
logs/
*.log
```

可以新增一个示例配置文件：

```text
sky-server/src/main/resources/application-example.yml
```

用于说明需要哪些配置项，但不包含真实密钥。

---

## 后续优化方向

* [ ] 补充数据库初始化 SQL；
* [ ] 补充接口调用示例；
* [ ] 增加统一参数校验；
* [ ] 增加全局异常处理说明；
* [ ] 完善订单管理端接口；
* [ ] 完善用户地址簿模块；
* [ ] 完善套餐管理模块；
* [ ] 增加店铺营业状态管理；
* [ ] 增加 Docker Compose，一键启动 MySQL、Redis 和后端服务；
* [ ] 增加单元测试和接口测试；
* [ ] 增加前端项目运行说明；
* [ ] 将敏感配置迁移到环境变量或配置中心。

---

## 常用命令

编译项目：

```bash
mvn clean package
```

启动服务端：

```bash
mvn -pl sky-server spring-boot:run
```

查看 Git 状态：

```bash
git status
```

提交 README：

```bash
git add README.md
git commit -m "docs: add project README"
git push origin master
```

如果你的默认分支是 `main`，则使用：

```bash
git push origin main
```

---

## 项目总结

本项目完成了外卖点餐系统后端的核心业务功能，覆盖管理端基础数据维护、用户端点餐下单、购物车、订单支付、JWT 鉴权、Redis 缓存、文件上传和接口文档等常见后端开发场景。通过该项目可以系统性地学习 Spring Boot 企业级项目的分层设计、数据库访问、接口设计、缓存使用和业务流程实现。
