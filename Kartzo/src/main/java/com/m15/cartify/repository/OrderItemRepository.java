package com.m15.cartify.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.m15.cartify.entity.OrderItem;
import com.m15.cartify.entity.Product;
import com.m15.cartify.entity.User;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    boolean existsByOrderUserAndProduct(User user, Product product);
}
