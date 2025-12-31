package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class FlightDto {
	private Long flightid;
	private String fromCity;
	private String toCity;
	private String departureDate;
	private String departureTime;
	private int price;
	private String flightStatus;
	private String delayedTime;
}
