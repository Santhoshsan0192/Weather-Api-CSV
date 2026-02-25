package com.kce.weather.entity;
import java.util.*;
import jakarta.persistence.*;
 
public class Weather {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	public String date;
	public String weather;
	public int temperature;
	public int humidity;
	public int pressure;
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getWeather() {
		return weather;
	}
	public void setWeather(String weather) {
		this.weather = weather;
	}
	public int getTemperature() {
		return temperature;
	}
	public void setTemperature(int temperature) {
		this.temperature = temperature;
	}
	public int getHumidity() {
		return humidity;
	}
	public void setHumidity(int humidity) {
		this.humidity = humidity;
	}
	public int getPressure() {
		return pressure;
	}
	public void setPressure(int pressure) {
		this.pressure = pressure;
	}
	@Override
	public String toString() {
		return "Weather [date=" + date + ", weather=" + weather + ", temperature=" + temperature + ", humidity="
				+ humidity + ", pressure=" + pressure + ", getDate()=" + getDate() + ", getWeather()=" + getWeather()
				+ ", getTemperature()=" + getTemperature() + ", getHumidity()=" + getHumidity() + ", getPressure()="
				+ getPressure() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	

}
