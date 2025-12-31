package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Booking;

public interface BookingRepo extends JpaRepository<Booking,Long> {

	List<Booking> findByUserId(Long userId);

	Optional<Booking>findByPnr(String pnr);
	
	

}
