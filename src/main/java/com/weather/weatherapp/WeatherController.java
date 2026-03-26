package com.weather.weatherapp;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @PostMapping("/analyze")
    public String analyze(@RequestBody WeatherRequest request) {
        return weatherService.analyzeWeather(request);
    }
}
