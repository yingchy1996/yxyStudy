@echo off
chcp 65001 >nul
echo ========================================
echo   清理数据库脏数据
echo ========================================
echo.
echo 这个脚本将清理订单中引用了已删除商品的数据
echo.
echo 请确保：
echo 1. MySQL 服务正在运行
echo 2. 数据库用户名是 root
echo 3. 数据库密码是 123456
echo.
pause
echo.
echo 正在清理数据...
echo.

mysql -u root -p123456 -e "USE supermarket; DELETE oi FROM order_item oi LEFT JOIN product p ON oi.product_id = p.id WHERE p.id IS NULL; DELETE o FROM orders o LEFT JOIN order_item oi ON o.id = oi.order_id WHERE oi.id IS NULL;"

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo   清理成功！
    echo ========================================
    echo.
    echo 现在可以重启项目了
    echo.
) else (
    echo.
    echo ========================================
    echo   清理失败！
    echo ========================================
    echo.
    echo 可能的原因：
    echo 1. MySQL 服务未启动
    echo 2. 用户名或密码不正确
    echo 3. 数据库不存在
    echo.
    echo 请手动执行 清理脏数据.sql 文件
    echo.
)

pause
