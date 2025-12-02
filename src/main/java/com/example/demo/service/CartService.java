package com.example.demo.service;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CartItemRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findByUser(user);
    }

    public void addToCart(User user, Integer productId, Integer quantity) {
        // 检查商品是否存在
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            throw new RuntimeException("商品不存在");
        }

        // 检查库存
        if (product.getStock() < quantity) {
            throw new RuntimeException("库存不足");
        }

        // 检查购物车是否已有该商品
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId);

        if (cartItem != null) {
            // 如果已存在，更新数量
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        } else {
            // 如果不存在，创建新的购物车项
            cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
        }

        cartItemRepository.save(cartItem);
    }

    public void updateCartItemQuantity(User user, Integer productId, Integer quantity) {
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId);
        if (cartItem != null) {
            if (quantity <= 0) {
                // 如果数量小于等于0，删除该购物车项
                cartItemRepository.delete(cartItem);
            } else {
                // 检查库存
                if (cartItem.getProduct().getStock() < quantity) {
                    throw new RuntimeException("库存不足");
                }
                cartItem.setQuantity(quantity);
                cartItemRepository.save(cartItem);
            }
        }
    }

    public void removeFromCart(User user, Integer productId) {
        cartItemRepository.deleteByUserAndProductId(user, productId);
    }

    public void clearCart(User user) {
        cartItemRepository.deleteByUser(user);
    }

    public Double getCartTotal(User user) {
        List<CartItem> cartItems = getCartItems(user);
        return cartItems.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    public int getCartItemCount(User user) {
        List<CartItem> cartItems = getCartItems(user);
        return cartItems.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}