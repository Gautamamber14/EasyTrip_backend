package com.externalClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.dto.UsersDto;

@FeignClient("USERSERVICE")
public interface UserClient {
	
	@PostMapping("/users/register") // Endpoint: http://localhost:8081/users/register
    public UsersDto registerUser( @RequestBody UsersDto user);

}
