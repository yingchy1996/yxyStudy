package com.example.demo.controller;

import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.entity.User;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DebugController {
    
    @Autowired
    private OrderService orderService;
    
    @GetMapping("/debug/orders")
    @ResponseBody
    public Map<String, Object> debugOrders(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                result.put("error", "用户未登录");
                return result;
            }
            
            result.put("userId", user.getId());
            result.put("username", user.getUsername());
            
            List<Order> orders = orderService.getUserOrders(user);
            result.put("orderCount", orders.size());
            
            // 检查每个订单
            for (int i = 0; i < orders.size(); i++) {
                Order order = orders.get(i);
                Map<String, Object> orderInfo = new HashMap<>();
                orderInfo.put("id", order.getId());
                orderInfo.put("status", order.getStatus());
                orderInfo.put("totalAmount", order.getTotalAmount());
                
                // 检查订单项
                List<OrderItem> items = order.getOrderItems();
                orderInfo.put("itemCount", items != null ? items.size() : 0);
                
                if (items != null) {
                    for (int j = 0; j < items.size(); j++) {
                        OrderItem item = items.get(j);
                        Map<String, Object> itemInfo = new HashMap<>();
                        itemInfo.put("id", item.getId());
                        itemInfo.put("quantity", item.getQuantity());
                        itemInfo.put("price", item.getPrice());
                        itemInfo.put("productName", item.getProductName());
                        itemInfo.put("displayName", item.getDisplayName());
                        
                        // 检查 product 是否存在
                        try {
                            if (item.getProduct() != null) {
                                itemInfo.put("productExists", true);
                                itemInfo.put("productId", item.getProduct().getId());
                            } else {
                                itemInfo.put("productExists", false);
                            }
                        } catch (Exception e) {
                            itemInfo.put("productError", e.getMessage());
                        }
                        
                        orderInfo.put("item_" + j, itemInfo);
                    }
                }
                
                result.put("order_" + i, orderInfo);
            }
            
            result.put("success", true);
            
        } catch (Exception e) {
            result.put("error", e.getMessage());
            result.put("errorClass", e.getClass().getName());
            
            // 获取堆栈信息
            StackTraceElement[] stack = e.getStackTrace();
            if (stack.length > 0) {
                result.put("errorLocation", stack[0].toString());
            }
        }
        
        return result;
    }
}
