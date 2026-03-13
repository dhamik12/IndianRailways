package com.example.demo.web;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.example.demo.dto.BookingInfoRequest;
import com.example.demo.dto.ConfirmTicketDetailsDto;
import com.example.demo.entity.Passenger;
import com.example.demo.service.ITicketService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(RailwaysController.class)
public class RailwaysControllerTest {
	
//	@MockitoBean
//	private ITicketService service;
//	
//	@Autowired
//	private MockMvc mockMvc;
//
//
//	@Test
//	@Disabled
//	void testTicketBooking() throws Exception {
//		Mockito.when(service.bookTicket(ArgumentMatchers.any(BookingInfoRequest.class)))
//		.thenReturn(12345);
//		
//		
//		
//		
//		Passenger passenger1=new Passenger();
//		passenger1.setAdhaarId(767645444333L);
//		passenger1.setAge(23);
//		passenger1.setBerthPreference("Upper");
//		passenger1.setGender("Female");
//		passenger1.setName("Anamika Goel");
//
//
//		Passenger passenger2=new Passenger();
//		passenger2.setAdhaarId(34256543231L);
//		passenger2.setAge(24);
//		passenger2.setBerthPreference("Upper");
//		passenger2.setGender("Male");
//		passenger2.setName("Ashoke Goel");
//
//		List<Passenger> passengerList=new ArrayList<>();
//		passengerList.add(passenger1);
//		passengerList.add (passenger2);
//		
//	
//		
//		BookingInfoRequest info=new BookingInfoRequest();
//		info.setBoardingStation("Howrah");
//		info.setDateOfJourney(LocalDate.of(2026, 02, 27));
//		info.setDestinationStation("Pune");
//		info.setTrainNumber(12345);
//		info.setPassengerDetails(passengerList);
//		
//		
//		ObjectMapper mapper=new ObjectMapper();
//		String json=mapper.writeValueAsString(passengerList);
//		
//		MockHttpServletRequestBuilder requestBuilder=MockMvcRequestBuilders.post("/book-ticket").contentType(MediaType.APPLICATION_JSON_VALUE).content(json);
//		ResultActions result = mockMvc.perform(requestBuilder);
//		MvcResult mvcRequest = result.andReturn();
//		MockHttpServletResponse response = mvcRequest.getResponse();
//		int statusCode = response.getStatus();
//		assertEquals(201,statusCode);
//		
//	}
//	
//	
//	@Test
//	@Disabled
//	void displayTicketInfo() throws Exception {
//		
//		
//		ConfirmTicketDetailsDto dto1=new ConfirmTicketDetailsDto();
//		dto1.setAdhaarId(123456789L);
//		dto1.setAge(32);
//		dto1.setBerthPreference("Middle");
//		dto1.setBoardingStation("Sealdha");
//		dto1.setBookingDateTime(LocalDateTime.of(2026, 03, 12, 13, 10,00));
//		dto1.setDepartureDateTime(LocalDateTime.of(2026, 03,29, 22, 20, 00));
//		dto1.setBookingStatus("CNF");
//		dto1.setDateOfJourney(LocalDate.of(2026, 03, 29));
//		dto1.setDestinationStation("Lucknow");
//		dto1.setGender("Male");
//		dto1.setName("Monalisha Mal");
//		dto1.setPnrNumber(12345678);
//		
//		ConfirmTicketDetailsDto dto2=new ConfirmTicketDetailsDto();
//		dto2.setAdhaarId(123456789L);
//		dto2.setAge(32);
//		dto2.setBerthPreference("Middle");
//		dto2.setBoardingStation("Sealdha");
//		dto2.setBookingDateTime(LocalDateTime.of(2026, 03, 12, 13, 10,00));
//		dto2.setDepartureDateTime(LocalDateTime.of(2026, 03,29, 22, 20, 00));
//		dto2.setBookingStatus("CNF");
//		dto2.setDateOfJourney(LocalDate.of(2026, 03, 29));
//		dto2.setDestinationStation("Lucknow");
//		dto2.setGender("Male");
//		dto2.setName("Monalisha Mal");
//		dto2.setPnrNumber(12345678);
//		
//		
//		List<ConfirmTicketDetailsDto> dtoList=new ArrayList<>();
//		dtoList.add(dto1);
//		dtoList.add(dto2);
//		
//		Mockito.when(service.viewTicketDetailsByPnrNumber(ArgumentMatchers.any())).thenReturn(dtoList);
//		
//		MockHttpServletRequestBuilder requestBuilder=MockMvcRequestBuilders.get("/get-details/12345");
//		ResultActions result = mockMvc.perform(requestBuilder);
//		MvcResult mvcRequest = result.andReturn();
//		MockHttpServletResponse response = mvcRequest.getResponse();
//		int statusCode = response.getStatus();
//		assertEquals(200,statusCode);
//		
//	}
//	

}
