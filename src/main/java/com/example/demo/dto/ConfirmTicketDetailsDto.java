package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.entity.Passenger;

public class ConfirmTicketDetailsDto {
	
	private Integer pnrNumber;
	private LocalDate dateOfJourney;
	private String boardingStation;
	private String destinationStation;
	private LocalDateTime bookingDateTime;
	private LocalDateTime departureDateTime;
	private String bookingStatus;
	private List<PassengerInfoRequest> passengerList;
	

	public ConfirmTicketDetailsDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public ConfirmTicketDetailsDto(Integer pnrNumber, LocalDate dateOfJourney, String boardingStation,
			String destinationStation, LocalDateTime bookingDateTime, LocalDateTime departureDateTime,
			String bookingStatus, List<PassengerInfoRequest> passengerList) {
		
		super();
		this.pnrNumber = pnrNumber;
		this.dateOfJourney = dateOfJourney;
		this.boardingStation = boardingStation;
		this.destinationStation = destinationStation;
		this.bookingDateTime = bookingDateTime;
		this.departureDateTime = departureDateTime;
		this.bookingStatus = bookingStatus;
		this.passengerList = passengerList;
	
	}

	@Override
	public String toString() {
		
		return "ConfirmTicketDetailsDto [pnrNumber=" + pnrNumber + ", dateOfJourney=" + dateOfJourney
				+ ", boardingStation=" + boardingStation + ", destinationStation=" + destinationStation
				+ ", bookingDateTime=" + bookingDateTime + ", departureDateTime=" + departureDateTime
				+ ", bookingStatus=" + bookingStatus + ", passengerList=" + passengerList + "]";
	}



	public Integer getPnrNumber() {
		return pnrNumber;
	}
	public void setPnrNumber(Integer pnrNumber) {
		this.pnrNumber = pnrNumber;
	}
	public LocalDate getDateOfJourney() {
		return dateOfJourney;
	}
	public void setDateOfJourney(LocalDate dateOfJourney) {
		this.dateOfJourney = dateOfJourney;
	}
	public String getBoardingStation() {
		return boardingStation;
	}
	public void setBoardingStation(String boardingStation) {
		this.boardingStation = boardingStation;
	}
	public String getDestinationStation() {
		return destinationStation;
	}
	public void setDestinationStation(String destinationStation) {
		this.destinationStation = destinationStation;
	}
	public LocalDateTime getBookingDateTime() {
		return bookingDateTime;
	}
	public void setBookingDateTime(LocalDateTime bookingDateTime) {
		this.bookingDateTime = bookingDateTime;
	}
	public LocalDateTime getDepartureDateTime() {
		return departureDateTime;
	}
	public void setDepartureDateTime(LocalDateTime departureDateTime) {
		this.departureDateTime = departureDateTime;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}


	public List<PassengerInfoRequest> getPassengerList() {
		return passengerList;
	}


	public void setPassengerList(List<PassengerInfoRequest> passengerList) {
		this.passengerList = passengerList;
	}
	
}
