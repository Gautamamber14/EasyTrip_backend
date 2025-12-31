package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Flight;
import com.example.demo.service.FlightService;


@RestController
@RequestMapping("/flight")
@CrossOrigin(origins = "http://localhost:4200")
public class FlightController {
	
	@Autowired
	private FlightService flightService;
		
	@PostMapping("/addflights") //http://localhost:8801/flight/addflights
	public ResponseEntity<Flight> addFlightInfo(@RequestBody Flight flight) {
		Flight saveFlight = flightService.saveFlight(flight);
		
		return ResponseEntity.ok(saveFlight);
	}
	
	
	
	@GetMapping("/getFlight") //http://localhost:8801/flight/getFlight
	public ResponseEntity<List<Flight>> getFlightsDetails(@RequestParam String fromCity, @RequestParam("toCity") String toCity, @RequestParam String departureDate) {
		List<Flight> flight = flightService.getFlightDetails(fromCity, toCity,departureDate);
		return new ResponseEntity<>(flight, HttpStatus.OK);

	}
	
	@GetMapping("/getFlightById/{flightId}") //http://localhost:8801/flight/getFlightById/{flightId}
	public ResponseEntity<Flight> getFlightById(@PathVariable Long flightId) {
	    Flight flight = flightService.getFlightById(flightId);
	    return new ResponseEntity<>(flight, HttpStatus.OK);
	}

	@GetMapping("/getAllFlight") //http://localhost:8801/flight/getAllFlight
	public ResponseEntity<List<Flight>> getAllFlight() {
		List<Flight> getFlight = flightService.findflights();
		return ResponseEntity.ok(getFlight);
	}
	
	@PutMapping("/updateFlight/{flightId}")
	public ResponseEntity<Flight> updateFlight(@PathVariable Long flightId,
	                                           @RequestParam String flightStatus,
	                                           @RequestParam String delayedTime,
	                                           @RequestParam String departureTime) {
	    Flight flight = flightService.getFlightById(flightId);
	    if (flight != null) {
	        flight.setFlightStatus(flightStatus);
	        flight.setDelayedTime(delayedTime);
	        flight.setDepartureTime(departureTime);
	        flightService.updateFlight(flight);
	        return new ResponseEntity<>(flight, HttpStatus.OK);
	    } else {
	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	    }
	}

	
}
