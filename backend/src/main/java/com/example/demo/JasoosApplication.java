package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

// import org.springframework.boot.autoconfigure.domain.EntityScan; // FIX: Remove this line
@EnableScheduling
@SpringBootApplication
// @EntityScan(...) // This is no longer needed
public class JasoosApplication {
	public static void main(String[] args) {
		SpringApplication.run(JasoosApplication.class, args);
	}
}
