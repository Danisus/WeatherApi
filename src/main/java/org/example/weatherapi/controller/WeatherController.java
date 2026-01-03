package org.example.weatherapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.weatherapi.dto.WeatherResponseDto;
import org.example.weatherapi.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public WeatherResponseDto getWeather(@RequestParam String city) {
        return weatherService.getWeather(city);
    }

}
