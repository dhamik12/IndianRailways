package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Passenger {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private Long adhaarId;
	private String name;
	private Integer age;
	private String gender;
	private String berthPreference;
	
	@OneToMany(mappedBy="passenger")
	private List<PassengerTicket> passengerTicket2=new ArrayList<PassengerTicket>();

	public Passenger(List<PassengerTicket> passengerTicket2) {
		super();
		this.passengerTicket2 = passengerTicket2;
	}
	

}
