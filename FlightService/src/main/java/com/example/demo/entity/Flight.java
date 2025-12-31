package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Flight {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	private Long flightid;
	private String fromCity;
	private String toCity;
	private String departureDate;
	private String departureTime;
	private int price;
	private String flightStatus;
	private String delayedTime;
	

}
