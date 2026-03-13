package com.example.demo.utility;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configure {
	
	public Configure() {
		
		System.out.println("Configuration");
	}

	@Bean
	PNRNumberGeneration customizeTicketNumber() {
		
		PNRNumberGeneration generate=new PNRNumberGeneration();
		return generate;
	}
}
