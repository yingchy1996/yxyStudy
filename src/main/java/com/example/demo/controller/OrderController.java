package com.example.demo.controller;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    @PostMapping("/create")
    public String createOrder(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        List<CartItem> cartItems = cartService.getCartItems(user);
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }

        try {
            Order order = orderService.createOrder(user, cartItems);
            return "redirect:/order/detail/" + order.getId();
        } catch (Exception e) {
            model.addAttribute("error", "创建订单失败: " + e.getMessage());
            return "redirect:/cart";
        }
    }

    @GetMapping("/detail/{orderId}")
    public String orderDetail(@PathVariable Integer orderId,
                              HttpSession session,
                              Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Order order = orderService.getOrderById(orderId);
        if (order == null || !order.getUser().getId().equals(user.getId())) {
            return "redirect:/";
        }

        model.addAttribute("order", order);
        return "order_detail";
    }

    @PostMapping("/pay/{orderId}")
    public String payOrder(@PathVariable Integer orderId,
                           HttpSession session,
                           Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        boolean success = orderService.payOrder(orderId);
        if (success) {
            model.addAttribute("message", "支付成功！");
        } else {
            model.addAttribute("error", "支付失败，订单不存在或状态不正确");
        }

        return "redirect:/order/detail/" + orderId;
    }

    @GetMapping("/list")
    public String orderList(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        List<Order> orders = orderService.getUserOrders(user);
        model.addAttribute("orders", orders);

        return "order_list";
    }
}