package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Flight;

public interface FlightRepo extends JpaRepository<Flight,Long> {


	List<Flight> findByFromCityAndToCityAndDepartureDate(String fromCity, String toCity, String departureDate);




}
