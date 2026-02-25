package com.kce.weather.service;

import com.opencsv.CSVReader;
import org.springframework.web.multipart.MultipartFile;
import com.kce.weather.entity.Weather;
import org.springframework.stereotype.Service;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Csvreader {
	public List<Weather> readCsv(MultipartFile file) throws Exception{
        List<Weather> weather=new ArrayList<>();
        try(CSVReader reader= new CSVReader( new InputStreamReader(file.getInputStream()))){
            reader.readNext();
            String[] row;
            while((row=reader.readNext())!=null){
            	Weather wth=new Weather();
            	wth.setDate(row[1]);
            	wth.setWeather(row[2]);
            	wth.setHumidity(Integer.parseInt(row[6]));
            	wth.setPressure(Integer.parseInt(row[8]));
            	wth.setTemperature(Integer.parseInt(row[11]));
            	weather.add(wth);
            }
        }
        return weather;
    }
}
