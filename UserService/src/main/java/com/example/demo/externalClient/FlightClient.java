package com.example.demo.externalClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Dto.FlightDto;


@FeignClient(name = "FLIGHTMANAGEMENT")
public interface FlightClient {
	@GetMapping("/flight/getFlightById/{flightId}")
    FlightDto getFlightById(@PathVariable Long flightId);
}
