-- 清理脏数据脚本
-- 用于修复订单中引用了已删除商品的问题

USE supermarket;

-- 1. 查看有问题的订单项（引用了不存在的商品）
SELECT oi.id, oi.order_id, oi.product_id, oi.quantity, oi.price
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
WHERE p.id IS NULL;

-- 2. 删除这些有问题的订单项
DELETE oi FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
WHERE p.id IS NULL;

-- 3. 查看是否有空订单（没有订单项的订单）
SELECT o.id, o.user_id, o.create_time, o.total_amount, o.status
FROM orders o
LEFT JOIN order_item oi ON o.id = oi.order_id
WHERE oi.id IS NULL;

-- 4. 删除空订单（可选）
DELETE o FROM orders o
LEFT JOIN order_item oi ON o.id = oi.order_id
WHERE oi.id IS NULL;

-- 5. 验证数据完整性
SELECT 
    '订单总数' as 类型, 
    COUNT(*) as 数量 
FROM orders
UNION ALL
SELECT 
    '订单项总数', 
    COUNT(*) 
FROM order_item
UNION ALL
SELECT 
    '有问题的订单项', 
    COUNT(*) 
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
WHERE p.id IS NULL;
