package com.example.demo.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.City;
import com.example.demo.Entity.Countires;
import com.example.demo.Repository.CityRepo;
import com.example.demo.Repository.AirportRepo;
import com.example.demo.Service.AirportService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AirportServiceImpl implements AirportService{
	
	@Autowired 
	private AirportRepo flightrepo;
	

	@Autowired
	private CityRepo cityRepository;

	

	@Override
	public Countires createAirportInfo(Countires country) {
		

		City city = country.getCity();
		if (city != null && city.getId() == null) {
			city = cityRepository.save(city);	
		}
		
		country.setCity(city);

		
		return flightrepo.save(country);
	}


	@Override
	public List<Countires> searchAirportInfoByCountry(String country) {
		
		
		return flightrepo.findByCountry(country);
	}






    
}
