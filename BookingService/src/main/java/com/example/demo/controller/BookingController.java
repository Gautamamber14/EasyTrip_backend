package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.BookingService;
import com.example.demo.dto.FlightDto;
import com.example.demo.entity.Booking;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("booking")
@CrossOrigin(origins = "http://localhost:4200")
public class BookingController {

	@Autowired
	private BookingService bookingService;

	
	@PostMapping("/createBooking") //http://localhost:8802/booking/createBooking
	public ResponseEntity<Booking> createBooking(@RequestBody Booking booking){
		Booking booking1 = bookingService.createBooking(booking.getUserId(), booking.getFlightId(), booking.getNumberOfPassenger(),booking.getPassengers());
		return new ResponseEntity<>(booking1, HttpStatus.CREATED);
	}
	
	@GetMapping("/getBookingByUserId/{userId}") //http://localhost:8802/booking/getBookingByUserId/{userId}
	public ResponseEntity<List<Booking>> getBookingByUserId(@PathVariable Long userId) {
	    List<Booking> bookings = bookingService.getBookingsByUserId(userId);
	    return new ResponseEntity<>(bookings, HttpStatus.OK);
	}
	
	@GetMapping("/getFlightByFlightId/{flightId}") //http://localhost:8801/booking/getFlightByFlightId/{flightId}
	public ResponseEntity<FlightDto> getFlightById(@PathVariable Long flightId) {
	    FlightDto flight = bookingService.getFlightById(flightId);
	    return new ResponseEntity<>(flight, HttpStatus.OK);
	}
	
	@GetMapping("/getBookingByPnr/{pnr}") //http://localhost:8802/booking/getBookingByPnr/{pnr}
	public Booking getMethodName(@PathVariable String pnr) {
		System.out.println("getBookingByPnr called");
		return bookingService.getBookingBypnr(pnr);
	}
	
}
