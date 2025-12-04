-- 修复订单数据脚本
USE supermarket;

-- 1. 为没有快照的订单项补充快照数据（如果商品还存在）
UPDATE order_item oi
INNER JOIN product p ON oi.product_id = p.id
SET 
    oi.product_name = p.name,
    oi.product_image_url = p.image_url
WHERE oi.product_name IS NULL OR oi.product_name = '';

-- 2. 为引用了不存在商品的订单项设置默认快照
UPDATE order_item oi
LEFT JOIN product p ON oi.product_id = p.id
SET 
    oi.product_name = '商品已下架',
    oi.product_image_url = '/images/placeholder.jpg'
WHERE p.id IS NULL AND (oi.product_name IS NULL OR oi.product_name = '');

-- 3. 验证修复结果
SELECT 
    oi.id,
    oi.product_id,
    oi.product_name,
    oi.product_image_url,
    CASE 
        WHEN p.id IS NULL THEN '商品已删除'
        ELSE '商品存在'
    END as product_status
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id;
