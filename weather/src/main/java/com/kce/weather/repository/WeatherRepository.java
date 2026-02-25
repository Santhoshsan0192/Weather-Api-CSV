package com.kce.weather.repository;
import  org.springframework.data.jpa.repository.JpaRepository;
import com.kce.weather.entity.Weather;
public interface WeatherRepository extends JpaRepository<Weather,Long>{
	
}
