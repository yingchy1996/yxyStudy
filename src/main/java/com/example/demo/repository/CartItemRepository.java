package com.example.demo.repository;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    List<CartItem> findByUser(User user);

    CartItem findByUserAndProductId(User user, Integer productId);

    @Transactional
    @Modifying
    @Query("DELETE FROM CartItem c WHERE c.user = ?1")
    void deleteByUser(User user);

    @Transactional
    @Modifying
    @Query("DELETE FROM CartItem c WHERE c.user = ?1 AND c.product.id = ?2")
    void deleteByUserAndProductId(User user, Integer productId);
}