-- 检查数据完整性
USE supermarket;

-- 1. 检查是否有引用不存在商品的订单项
SELECT 
    oi.id as order_item_id,
    oi.order_id,
    oi.product_id,
    oi.product_name as snapshot_name,
    p.id as product_exists
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
WHERE p.id IS NULL;

-- 2. 检查订单项的快照数据
SELECT 
    oi.id,
    oi.product_id,
    oi.product_name,
    oi.product_image_url,
    p.name as current_product_name
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
LIMIT 10;

-- 3. 检查订单数据
SELECT * FROM orders LIMIT 5;
