package com.m15.cartify.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.m15.cartify.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	boolean existsByEmail(String email);

	boolean existsByMobile(Long mobile);

	Optional<User> findByEmail(String email);

	long countByRole(String role);
}
