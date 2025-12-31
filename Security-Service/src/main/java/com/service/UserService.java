package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dto.UsersDto;
import com.entity.UserInfo;
import com.externalClient.UserClient;
import com.repository.UserInfoRepository;

@Service
public class UserService {
	@Autowired
	private UserInfoRepository repository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
//	@Autowired
//	private UserClient userClient;
	
	
	public String addUser(UserInfo userInfo) {
	    String name = userInfo.getName();
	    String role = userInfo.getRoles();
	    
	    UserInfo existingUser = repository.findByName(name).orElse(null);
	    
	    if (existingUser == null) {
	        if ("USER".equalsIgnoreCase(role) || "ADMIN".equalsIgnoreCase(role)) {
	            userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
	            UserInfo savedUser = repository.save(userInfo);
	            
	            return "Registration Successfully";
	        } else {
	            return "Invalid role";
	        }
	    } else {
	        return "This Username is Already Registered.";
	    }
	}

	public String getRoles(String username) {
		UserInfo obj2 = repository.findByName(username).orElse(null);
		if (obj2 != null) {
			return obj2.getRoles();
		}
		return "Not Found";
	}
}
