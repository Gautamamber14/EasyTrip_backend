package com.example.demo.Repository;

import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.City;

public interface CityRepo extends JpaRepository<City, Long>{

}
