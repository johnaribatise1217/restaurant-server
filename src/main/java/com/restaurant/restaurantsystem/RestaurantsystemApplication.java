package com.restaurant.restaurantsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef="auditAwareImpl")
public class RestaurantsystemApplication {

	static{
		com.restaurant.restaurantsystem.EnvLoader loader = 
		new com.restaurant.restaurantsystem.EnvLoader();
	}

	public static void main(String[] args) {
		SpringApplication.run(RestaurantsystemApplication.class, args);
	}

}
