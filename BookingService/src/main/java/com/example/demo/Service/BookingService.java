package com.example.demo.Service;

import java.util.List;

import com.example.demo.dto.FlightDto;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Passenger;

public interface BookingService {

//	Booking createBooking(Long userId, Long flightId,Long numberOfPassenger, Passenger passenger);

	List<Booking> getBookingsByUserId(Long userId);

	Booking createBooking(Long userId, Long flightId, Long numberOfPassenger, List<Passenger> passengers);

	FlightDto getFlightById(Long flightId);

	Booking getBookingBypnr(String pnr);



	

}
