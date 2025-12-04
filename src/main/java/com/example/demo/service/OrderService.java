package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;  // 使用ProductService而不是ProductRepository

    @Transactional
    public Order createOrder(User user, List<CartItem> cartItems) {
        // 创建订单
        Order order = new Order();
        order.setUser(user);
        order.setCreateTime(new Date());
        order.setStatus("待支付");

        // 计算总金额
        Double totalAmount = cartItems.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
        order.setTotalAmount(totalAmount);

        // 保存订单
        order = orderRepository.save(order);

        // 创建订单项并减少库存
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());
            
            // 保存商品快照 - 即使商品被删除，订单也能显示
            orderItem.setProductName(cartItem.getProduct().getName());
            orderItem.setProductImageUrl(cartItem.getProduct().getImageUrl());
            
            orderItemRepository.save(orderItem);

            // 减少商品库存 - 通过ProductService来操作
            Product product = cartItem.getProduct();
            product.setStock(product.getStock() - cartItem.getQuantity());
            productService.saveProduct(product);  // 使用ProductService的方法
        }

        // 清空购物车
        cartService.clearCart(user);

        return order;
    }

    public List<Order> getUserOrders(User user) {
        return orderRepository.findByUserOrderByCreateTimeDesc(user);
    }

    public Order getOrderById(Integer orderId) {
        return orderRepository.findByIdWithItems(orderId).orElse(null);
    }

    @Transactional
    public boolean payOrder(Integer orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order != null && "待支付".equals(order.getStatus())) {
            order.setStatus("已支付");
            orderRepository.save(order);
            return true;
        }
        return false;
    }
}