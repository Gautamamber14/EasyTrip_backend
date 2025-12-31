package com.example.demo.entity;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Booking {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long bookingId;
		private Long userId;
		private Long flightId;
		private Long numberOfPassenger;
		private String pnr;
		
		 @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
//		 @JsonManagedReference
		 private List<Passenger> passengers;
		 
		// @ManyToOne @JoinColumn(name = "passenger_id", referencedColumnName = "id") private Passenger passenger;
	
}
