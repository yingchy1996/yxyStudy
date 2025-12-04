@echo off
chcp 65001 >nul
echo ========================================
echo   超市在线购物系统 - 开发模式启动
echo ========================================
echo.

echo [提示] 开发模式启动（无需编译打包）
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

call mvnw.cmd spring-boot:run

pause
