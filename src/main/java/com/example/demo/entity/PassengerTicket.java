package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PassengerTicket {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="passenger_id")
	private Passenger passenger;
	
	@ManyToOne
	@JoinColumn(name="ticketInfo_id")
	private TicketInfo ticket;
	private LocalDateTime bookingDateTime;
	private LocalDateTime departureDateTime;
	private String bookingStatus; //CNF,RAC
	


} 
