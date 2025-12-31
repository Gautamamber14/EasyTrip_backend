package com.example.demo.Service;

import java.util.List;

import com.example.demo.Dto.FlightDto;
import com.example.demo.Dto.UserDto;
import com.example.demo.entity.User;


public interface UserService {

	UserDto loginUser(String userName, String password);
	
	User registerUser(User user);
//
//	
//
	List<User> finduser();
//
//
//
//	UserDto loginUser(String userName, String password);

	FlightDto getFlightById(Long flightId);

	


}
