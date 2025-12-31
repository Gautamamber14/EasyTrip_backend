package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.LoginResponse;
import com.example.demo.Dto.UserDto;
import com.example.demo.Service.UserService;
import com.example.demo.Dto.FlightDto;
import com.example.demo.entity.User;
import com.example.demo.util.JWTUtil;


@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:4200") 
public class UserController {
	
	@Autowired
	private UserService userService;
	

	
	@PostMapping("/register")  // 
    public ResponseEntity<User> registeredUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    @PostMapping("/login") // Open to all users
    public ResponseEntity<LoginResponse> login(@RequestBody User user) {
        UserDto userDto = userService.loginUser(user.getUserName(), user.getPassword());
        String token = JWTUtil.generateToken(userDto.getUserName(), userDto.getRole()); // Generates JWT token
        return ResponseEntity.ok(new LoginResponse(userDto.getUserId(),userDto.getFullName(),userDto.getRole(), token));
    }
	 
	 @GetMapping("/getusers") //http://localhost:8803/user/getusers
	 public ResponseEntity<List<User>> getAllUser() {
		 
		 List<User> getAllUser = userService.finduser();
	 	return ResponseEntity.ok(getAllUser);
	 }
	 
	 
	 @GetMapping("/getFlightByFlightId/{flightId}") //http://localhost:8803/user/getFlightByFlightId/{flightId}
		public ResponseEntity<FlightDto> getFlightById(@PathVariable Long flightId) {
		    FlightDto flight = userService.getFlightById(flightId);
		    return new ResponseEntity<>(flight, HttpStatus.OK);
		}

	 
}
