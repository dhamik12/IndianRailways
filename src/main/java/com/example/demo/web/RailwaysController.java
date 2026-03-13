package com.example.demo.web;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BookingInfoRequest;
import com.example.demo.dto.ConfirmTicketDetailsDto;

import com.example.demo.service.ITicketService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="ticket booking controller",
description="This API will store passenger info & generate ticket")
public class RailwaysController {
	
	@Autowired
	private ITicketService service;
	
	@PostMapping("/book-ticket")
	@Operation(summary="Post Operation", description="This API will take passenger info & generate ticket number")
	public ResponseEntity<Integer> generateTicket(@RequestBody BookingInfoRequest bookingInfo){
		
		Integer pnrNumber = service.bookTicket(bookingInfo);
		return new ResponseEntity<Integer>(pnrNumber,HttpStatus.CREATED);
	}
	
	@GetMapping("/get-details/{pnr}")
	@Operation(summary="Get Operation", description="This API will take PNR number and generate full ticket details.")
	public ResponseEntity<ConfirmTicketDetailsDto> displayTicketInfo(@PathVariable("pnr")Integer pnrNumber){
		
	  ConfirmTicketDetailsDto response = service.viewTicketDetailsByPnrNumber(pnrNumber);
		return new ResponseEntity<ConfirmTicketDetailsDto>(response,HttpStatus.OK);
	}
	
	
	
	

}
