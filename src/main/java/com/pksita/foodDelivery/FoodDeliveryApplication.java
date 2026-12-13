package com.pksita.foodDelivery;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		servers = {
				@Server(url = "/", description = "Current Railway Server")
		}
)

@SpringBootApplication
public class FoodDeliveryApplication {
	public static void main(String[] args) {
		SpringApplication.run(FoodDeliveryApplication.class, args);
	}
}
