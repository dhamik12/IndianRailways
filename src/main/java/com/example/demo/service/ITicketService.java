package com.example.demo.service;




import com.example.demo.dto.BookingInfoRequest;
import com.example.demo.dto.ConfirmTicketDetailsDto;


public interface ITicketService {
	
	public Integer bookTicket(BookingInfoRequest bookingInfo);        
	public ConfirmTicketDetailsDto viewTicketDetailsByPnrNumber(Integer pnrNumber);

}
