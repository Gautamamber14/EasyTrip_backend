package com.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JWTResponse {
		private String token;
	    private Long userId;
	    private String roles;
	    private String customerName;
	    
}
