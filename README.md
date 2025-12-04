# 超市在线购物系统

基于 Spring Boot 的超市在线购物管理系统，支持用户购物和管理员商品管理功能。

## 功能特性

### 用户端功能
- 用户注册与登录
- 商品浏览与搜索
- 商品详情查看
- 购物车管理
- 订单创建与支付
- 订单历史查看

### 管理端功能
- 商品添加与编辑
- 商品图片上传
- 库存管理
- 商品列表管理

## 技术栈

- **后端框架**: Spring Boot 2.7.0
- **数据库**: MySQL 8.0
- **ORM**: Spring Data JPA (Hibernate)
- **模板引擎**: Thymeleaf
- **构建工具**: Maven
- **Java 版本**: JDK 1.8

## 快速开始

### 1. 环境准备

- JDK 1.8+
- MySQL 8.0+
- Maven 3.6+

### 2. 数据库配置

创建数据库：
```sql
CREATE DATABASE supermarket CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

修改配置文件 `src/main/resources/application.properties`（如需要）：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/supermarket?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=123456
```

### 3. 启动项目

```bash
# 方式一：使用 Maven 命令
.\mvnw.cmd spring-boot:run

# 方式二：打包后运行
.\mvnw.cmd clean package -DskipTests
java -jar target\supermarket-0.0.1-SNAPSHOT.jar
```

### 4. 访问系统

- 首页: http://localhost:8080
- 管理后台: http://localhost:8080/admin/dashboard

### 5. 默认账号

**管理员账号**
- 用户名: `admin`
- 密码: `admin123`

**普通用户**
- 需要自行注册

## 项目结构

```
22/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── config/          # 配置类
│   │   │   ├── controller/      # 控制器
│   │   │   ├── entity/          # 实体类
│   │   │   ├── repository/      # 数据访问层
│   │   │   ├── service/         # 业务逻辑层
│   │   │   └── DemoApplication.java
│   │   └── resources/
│   │       ├── static/          # 静态资源
│   │       │   └── uploads/     # 上传图片目录
│   │       ├── templates/       # Thymeleaf 模板
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 数据模型

- **User**: 用户信息（用户名、密码、角色等）
- **Product**: 商品信息（名称、价格、库存、图片等）
- **CartItem**: 购物车项（用户、商品、数量）
- **Order**: 订单信息（用户、总金额、状态等）
- **OrderItem**: 订单项（订单、商品、数量、价格）

## 开发说明

### 添加新功能

1. 在 `entity` 包中定义实体类
2. 在 `repository` 包中创建 Repository 接口
3. 在 `service` 包中实现业务逻辑
4. 在 `controller` 包中创建控制器
5. 在 `templates` 目录中创建视图模板

### 数据库迁移

项目使用 JPA 自动建表（`spring.jpa.hibernate.ddl-auto=update`），首次启动会自动创建表结构。

## 注意事项

1. 密码当前为明文存储，仅供学习使用
2. 图片上传路径为项目内部目录
3. 首次启动会自动初始化管理员账号和测试商品数据

## License

MIT License
