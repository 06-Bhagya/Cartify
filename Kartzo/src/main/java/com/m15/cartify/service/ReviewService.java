package com.m15.cartify.service;

import com.m15.cartify.entity.User;

public interface ReviewService {
    void addReview(User user, Long productId, int rating, String comment) throws Exception;
    boolean canUserReviewProduct(User user, Long productId);
}
