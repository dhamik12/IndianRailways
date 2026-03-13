package com.example.demo.exception;

public class TicketNotFoundException extends RuntimeException

{
	
	public TicketNotFoundException(String msg) {
		super(msg);
	}

}
