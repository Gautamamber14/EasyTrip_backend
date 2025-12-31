package com.example.demo.ServiceImpl;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.BookingRepo;
import com.example.demo.Repository.PassengerRepo;
import com.example.demo.Service.BookingService;
import com.example.demo.dto.FlightDto;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Passenger;
import com.example.demo.externalClient.FlightClient;


@Service
public class BookingServiceImpl implements BookingService{
	
	@Autowired
	private BookingRepo bookingRepo;
	
	@Autowired
	private FlightClient flightClient;
	
	@Autowired
	private PassengerRepo passengerRepo;

//	@Override
//	public Booking createBooking(Long userId, Long flightId,Long numberOfPassenger, Passenger passenger) {
//		
//		Booking booking = new Booking();
//		booking.setFlightId(flightId);
//		booking.setUserId(userId);
//		booking.setNumberOfPassenger(numberOfPassenger);
//		 String pnr = String.format("%012d", new Random().nextLong() & Long.MAX_VALUE);
//		    booking.setPnr(pnr);
//		
//		Passenger savedPassenger = passengerRepo.save(passenger);
//		
//		booking.setPassenger(passenger);
//		
//		return bookingRepo.save(booking);
//
//	}
	
	@Override
	public Booking createBooking(Long userId, Long flightId, Long numberOfPassenger, List<Passenger> passengers) {
	    Booking booking = new Booking();
	    booking.setUserId(userId);
	    booking.setFlightId(flightId);
	    booking.setNumberOfPassenger(numberOfPassenger);

	    // Generate a unique 12-digit PNR
	    String pnr = String.format("%012d", new Random().nextLong() & Long.MAX_VALUE);
	    booking.setPnr(pnr);

	    Booking savedBooking = bookingRepo.save(booking);

	    // Save each passenger and associate them with booking
	    if (passengers != null) {
	        for (Passenger passenger : passengers) {
	            passenger.setBooking(savedBooking);
	            passengerRepo.save(passenger);
	        }
	        savedBooking.setPassengers(passengers);
	    }

	    return savedBooking;
	}



	@Override
	public List<Booking> getBookingsByUserId(Long userId) {
		// TODO Auto-generated method stub
		return bookingRepo.findByUserId(userId);
	}



	@Override
	public FlightDto getFlightById(Long flightId) {
		
		return flightClient.getFlightById(flightId);
	}



	@Override
	public Booking getBookingBypnr(String pnr) {
		
		return bookingRepo.findByPnr(pnr).orElseThrow(() -> new RuntimeException("Booking not found"));
	}

	


	
	

}
