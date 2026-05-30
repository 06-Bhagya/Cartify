package com.m15.cartify.dto;

import java.util.List;

import com.m15.cartify.entity.Order;

import lombok.Data;

@Data
public class DashboardDto {
    private Double totalRevenue;
    private Long totalOrders;
    private Long totalUsers;
    private Long totalProducts;
    private List<Order> recentOrders;
}
