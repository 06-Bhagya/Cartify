package com.m15.cartify.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.m15.cartify.entity.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCode(String code);
}
