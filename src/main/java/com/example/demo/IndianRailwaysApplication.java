package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@OpenAPIDefinition(
		
		info=@Info(
				
				title="Ticket Booking API",
				version="v1.0",
				description="This API will book & generate ticket"
				
				),
		
		servers=@Server(
				
				url="http://localhost:8080/train",
				description="This API is deployed in the following URL location."
				)
		)
public class IndianRailwaysApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(IndianRailwaysApplication.class, args);
	}

}
