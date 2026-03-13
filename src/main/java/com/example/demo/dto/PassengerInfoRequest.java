package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PassengerInfoRequest {
	
	private Long adhaarId;
	private String name;
	private Integer age;
	private String gender;
	private String berthPreference;
	

}
