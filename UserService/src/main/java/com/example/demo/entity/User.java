package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Id
	    private Long userId;	
	    
	    private String role;
	    @Column(unique = true)
	    private String userName;
	    private String fullName;
	    private String userNumber;
	    private String email;
	    private String password; 
	    
}
