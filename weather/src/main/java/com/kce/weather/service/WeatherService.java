package com.kce.weather.service;
import org.springframework.stereotype.Service;
import java.util.List;

import com.kce.weather.entity.Weather;
import com.kce.weather.repository.WeatherRepository;

@Service
public class WeatherService {
	
	private final WeatherRepository weatherRepository;
	
	public WeatherService(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    public Weather saveWeather(Weather weather) {
        return weatherRepository.save(weather);
    }
    
    public Weather getWeatherById(Long id) {
    	return weatherRepository.findById(id).orElse(null);
    }
    
    public List<Weather> getallWeather() {
        return weatherRepository.findAll();
    }

    public Weather updateWeather(Long id, Weather weatherDetails) {
    	Weather weather = weatherRepository.findById(id).orElse(null);
        if (weather != null) {
        	weather.setDate(weatherDetails.getDate());
        	weather.setWeather(weatherDetails.getWeather());
            return weatherRepository.save(weather);
        }
        return null;
    }
	public void deleteById(Long id) {
		Weather weather = weatherRepository.findById(id).orElse(null);
    	if(weather!=null) {
    		weatherRepository.deleteById(id);
    	}else {
    		System.out.println("Weather Not Found");
    	}
    }

}
