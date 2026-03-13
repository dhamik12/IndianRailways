package com.example.demo.advice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exception.TicketNotFoundException;

@RestControllerAdvice
public class RailwaysControllerAdvice {
	
	
	@ExceptionHandler(TicketNotFoundException.class)
	public ResponseEntity<ErrorDetails> ticketNotFoundOccured(TicketNotFoundException tnfe){
		
		ErrorDetails error=new ErrorDetails(tnfe.getMessage(),LocalDateTime.now());
		return new ResponseEntity<ErrorDetails>(error,HttpStatus.CREATED);
		
		
	}
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> generalExceptionOccured(Exception e){
		
		ErrorDetails error=new ErrorDetails(e.getMessage(),LocalDateTime.now());
		return new ResponseEntity<ErrorDetails>(error,HttpStatus.CREATED);
		
		
	}
		
	

}
