package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Flight;

public interface FlightService {

	Flight saveFlight(Flight flight);

	List<Flight> getFlightDetails(String fromCity, String toCity, String departureDate);

	Flight getFlightById(Long flightId);

	List<Flight> findflights();

	void updateFlight(Flight flight);

}
