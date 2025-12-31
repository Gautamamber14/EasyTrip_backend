package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Countires {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long Id;
	private String country;
	

	@ManyToOne
	@JoinColumn(name = "city_id", referencedColumnName = "id")
	private City city;


	
}
