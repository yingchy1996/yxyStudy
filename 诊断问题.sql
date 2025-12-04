-- 诊断订单数据问题
USE supermarket;

-- 1. 检查订单表
SELECT '=== 订单表 ===' as info;
SELECT * FROM orders;

-- 2. 检查订单项表
SELECT '=== 订单项表 ===' as info;
SELECT 
    id,
    order_id,
    product_id,
    quantity,
    price,
    product_name,
    product_image_url
FROM order_item;

-- 3. 检查有问题的订单项（product_name 为空）
SELECT '=== 有问题的订单项（快照为空）===' as info;
SELECT 
    oi.id,
    oi.order_id,
    oi.product_id,
    oi.product_name,
    p.name as current_product_name
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
WHERE oi.product_name IS NULL OR oi.product_name = '';

-- 4. 检查引用了不存在商品的订单项
SELECT '=== 引用了不存在商品的订单项 ===' as info;
SELECT 
    oi.id,
    oi.order_id,
    oi.product_id,
    oi.product_name
FROM order_item oi
LEFT JOIN product p ON oi.product_id = p.id
WHERE p.id IS NULL;
