package com.m15.cartify.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.m15.cartify.entity.Product;
import com.m15.cartify.entity.Review;
import com.m15.cartify.entity.User;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    boolean existsByUserAndProduct(User user, Product product);
    long countByProduct(Product product);
}
