package com.example.demo.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.FlightDto;
import com.example.demo.Dto.UserDto;
import com.example.demo.Repository.UserRepo;
import com.example.demo.Service.UserService;
import com.example.demo.entity.User;
import com.example.demo.externalClient.FlightClient;

@Service
public class UserServiceImpl implements UserService {
		
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private FlightClient flightClient;
	
	@Override
	public User registerUser(User user) {  
		 System.out.println("user data" + user);
		return userRepo.save(user);
	}


	@Override
	public List<User> finduser() {
		return userRepo.findAll();
	}

	@Override
	public UserDto loginUser(String userName, String password) {
	    User user = userRepo.findByUserName(userName)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    if (!user.getPassword().equals(password)) {
	        throw new RuntimeException("Invalid credentials");
	    }

	    return new UserDto(user.getUserId(),user.getUserName(),user.getRole(),user.getFullName());
	}

	@Override
	public FlightDto getFlightById(Long flightId) {
		// TODO Auto-generated method stub
		return flightClient.getFlightById(flightId);
	}




}
