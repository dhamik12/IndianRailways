package com.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.entity.Passenger;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingInfoRequest {
	
	private Integer trainNumber;
	private String boardingStation;
	private String destinationStation;
	private LocalDate dateOfJourney;
	private List<PassengerInfoRequest> passengerDetails;

}
