package com.m15.cartify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CartifyApplication {

	public static void main(String[] args) {
		SpringApplication.run(CartifyApplication.class, args);
	}

}