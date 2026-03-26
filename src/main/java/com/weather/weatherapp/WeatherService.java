package com.weather.weatherapp;

import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    public String analyzeWeather(WeatherRequest request) {

        WeatherStation station = new WeatherStation(request);

        return station.generateFullReport();
    }
}
