package com.example.demo.utility;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.repo.IPassengerTicketRepo;
import com.example.demo.repo.ITicketBookingRepo;


public class PNRNumberGeneration {
	
	@Autowired
	private ITicketBookingRepo repo;
	
	public Integer generatingPnrNumber() {
		
		Random random=new Random();
		Integer number;
		do {
			number=100000+random.nextInt(1, 899999);
		}	
		while(repo.existsByPnrNumber(number));
		return number;
	}
	

}
