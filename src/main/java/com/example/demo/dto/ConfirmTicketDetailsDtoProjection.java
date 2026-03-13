package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface ConfirmTicketDetailsDtoProjection {
	
		Integer getPnrNumber();
	    String getName();
	    Long getAdhaarId();
	    Integer getAge();
	    String getGender();
	    String getBerthPreference();
	    LocalDate getDateOfJourney();
	    String getBoardingStation();
	    String getDestinationStation();
	    LocalDateTime getBookingDateTime();
	    String getBookingStatus();
	    LocalDateTime getDepartureDateTime();
		
	}


