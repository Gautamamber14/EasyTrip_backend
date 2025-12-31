package com.example.demo.Service;


import java.util.List;

import com.example.demo.Entity.Countires;




public interface AirportService {
	
	
	Countires createAirportInfo(Countires country);

	List<Countires> searchAirportInfoByCountry(String country);

	
		
}
