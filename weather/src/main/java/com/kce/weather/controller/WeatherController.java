package com.kce.weather.controller;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.kce.weather.entity.Weather;
import com.kce.weather.service.WeatherService;
 @RestController
 @RequestMapping("/weather")
public class WeatherController {
	 private final WeatherService weatherService ;
	 
	 public WeatherController(WeatherService weatherService) {
		 this.weatherService=weatherService;
	 }
	 @PostMapping
	 public Weather saveWeather(@RequestBody Weather weather) {
		 return weatherService.saveWeather(weather);
	 }
	 @GetMapping("/{id}")
	 public Weather getWeatherById(@PathVariable Long id){
		 return weatherService.getWeatherById(id);
	 }
	 @PutMapping("/{id}")
	 public Weather updateWeather(@PathVariable Long id,@RequestBody Weather weather) {
		 return weatherService.updateWeather(id, weather);
		 
	 }
	 @GetMapping
	 public List<Weather> getallWeather(){
		 return weatherService.getallWeather();
	 }
		@DeleteMapping("/{id}")
		public String deteleUser(@PathVariable Long id) {
			weatherService.deleteById(id);
			return "Weather deleted successfully"; 
		}
}
