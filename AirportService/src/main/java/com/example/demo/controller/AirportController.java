package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Countires;
import com.example.demo.Service.AirportService;

@RestController
@RequestMapping("/airport")
@CrossOrigin(origins = "http://localhost:4200")
public class AirportController {
	
	@Autowired
	private AirportService flightService;

	 
	@PostMapping("/airportInfo")  //http://localhost:8804/airport/airportInfo
	public Countires airportInfo(@RequestBody Countires country ) {
		Countires airportInfo = flightService.createAirportInfo(country);
		return airportInfo;
	}
	
	@GetMapping("/airportSearch") //http://localhost:8804/airport/aiportSearch
	public ResponseEntity<List<Countires>> airportSearch(@RequestParam String country){
		
		List<Countires> searchResult = flightService.searchAirportInfoByCountry(country);
		if (!searchResult.isEmpty()) {
			return ResponseEntity.ok(searchResult);
		} 
		return ResponseEntity.status(404).body(null);
	}
}
