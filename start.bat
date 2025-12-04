@echo off
chcp 65001 >nul
echo ========================================
echo   超市在线购物系统 - 启动脚本
echo ========================================
echo.

echo [1/3] 检查 Java 环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未检测到 Java 环境，请先安装 JDK 1.8+
    pause
    exit /b 1
)
echo [✓] Java 环境检测成功
echo.

echo [2/3] 编译项目...
call mvnw.cmd clean package -DskipTests
if %errorlevel% neq 0 (
    echo [错误] 项目编译失败
    pause
    exit /b 1
)
echo [✓] 项目编译成功
echo.

echo [3/3] 启动应用...
echo.
echo ========================================
echo   启动信息
echo ========================================
echo   访问地址: http://localhost:8080
echo   管理后台: http://localhost:8080/admin/dashboard
echo   管理员账号: admin / admin123
echo ========================================
echo.
echo 按 Ctrl+C 停止服务器
echo.

java -jar target\supermarket-0.0.1-SNAPSHOT.jar

pause
