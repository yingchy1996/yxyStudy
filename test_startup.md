# 项目启动测试清单

## 启动前检查

- [ ] MySQL 服务已启动
- [ ] 数据库 `supermarket` 已创建
- [ ] 端口 8080 未被占用

## 启动命令

```bash
cd 22
.\mvnw.cmd spring-boot:run
```

## 预期输出

启动成功后，应该看到类似以下日志：

```
创建默认管理员账户：admin/admin123
初始化测试商品数据...
测试商品数据初始化完成！
Tomcat started on port(s): 8080 (http)
Started DemoApplication in X.XXX seconds
```

## 功能测试步骤

### 1. 测试首页
- 访问: http://localhost:8080
- 预期: 显示商品列表（6个测试商品）

### 2. 测试用户注册
- 访问: http://localhost:8080/register
- 填写注册信息
- 预期: 注册成功，跳转到登录页

### 3. 测试用户登录
- 访问: http://localhost:8080/login
- 使用注册的账号登录
- 预期: 登录成功，跳转到首页，显示用户名

### 4. 测试购物车
- 在首页点击"加入购物车"
- 访问: http://localhost:8080/cart
- 预期: 显示购物车商品

### 5. 测试订单
- 在购物车页面点击"结算"
- 预期: 创建订单成功，跳转到订单详情页

### 6. 测试管理员登录
- 退出当前账号
- 使用 admin/admin123 登录
- 访问: http://localhost:8080/admin/dashboard
- 预期: 显示商品管理页面

### 7. 测试添加商品
- 在管理后台点击"添加商品"
- 填写商品信息
- 预期: 商品添加成功

## 常见问题排查

### 问题1: 数据库连接失败
```
Error: Communications link failure
```
**解决方案**:
1. 检查 MySQL 是否启动
2. 确认数据库名称、用户名、密码
3. 检查 application.properties 配置

### 问题2: 端口被占用
```
Error: Port 8080 was already in use
```
**解决方案**:
修改 application.properties:
```properties
server.port=8081
```

### 问题3: 图片上传失败
**解决方案**:
确保 `src/main/resources/static/uploads/` 目录存在且有写权限

## 数据库验证

启动成功后，可以连接数据库查看表结构：

```sql
USE supermarket;
SHOW TABLES;

-- 应该看到以下表：
-- cart_item
-- order_item
-- orders
-- product
-- user

-- 查看初始数据
SELECT * FROM user;      -- 应该有 1 个管理员
SELECT * FROM product;   -- 应该有 6 个测试商品
```
