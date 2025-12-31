package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Countires;

public interface AirportRepo extends JpaRepository<Countires, Long>{


	List<Countires> findByCountry(String country);


}
