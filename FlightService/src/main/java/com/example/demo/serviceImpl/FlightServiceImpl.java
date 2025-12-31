package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Flight;
import com.example.demo.repository.FlightRepo;
import com.example.demo.service.FlightService;

@Service
public class FlightServiceImpl implements FlightService {
	
	@Autowired
	private FlightRepo flightRepo;

	@Override
	public Flight saveFlight(Flight flight) {
			flight.setFlightStatus("OnTime");
			flight.setDelayedTime("No delaye");
		 return flightRepo.save(flight);
	}

	@Override
	public List<Flight> getFlightDetails(String fromCity, String toCity, String departureDate) {
	
		return flightRepo.findByFromCityAndToCityAndDepartureDate(fromCity, toCity, departureDate);
	}
	
	@Override
	public Flight getFlightById(Long flightId) {
	    return flightRepo.findById(flightId).orElse(null);
	}

	@Override
	public List<Flight> findflights() {

		return flightRepo.findAll();
	}

	@Override
	public void updateFlight(Flight flight) {
		 flightRepo.save(flight);
		
	}


}
