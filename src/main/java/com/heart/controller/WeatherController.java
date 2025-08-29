package com.heart.controller;

import com.heart.domain.WeatherInfo;
import com.heart.service.impl.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherService weatherService;

    @GetMapping("/realtime/{cityCode}")
    public WeatherInfo getRealtimeWeather(@PathVariable String cityCode) {
        return weatherService.getRealtimeWeather(cityCode);
    }

    @GetMapping("/forecast/{cityCode}")
    public WeatherInfo getWeatherForecast(@PathVariable String cityCode) {
        return weatherService.getWeatherForecast(cityCode);
    }

}
