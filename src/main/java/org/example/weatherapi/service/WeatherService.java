package org.example.weatherapi.service;

import lombok.RequiredArgsConstructor;
import org.example.weatherapi.dto.WeatherResponseDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WebClient webClient;
    private final String apiKey = "10b3c4a8716d3abf79fa11ee3eb9b223";

    @Cacheable(value = "weather", key = "#city.toLowerCase()")
    public WeatherResponseDto getWeather(String city) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/weather")
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .queryParam("units", "metric")
                        .queryParam("lang", "ru")
                        .build())
                .retrieve()
                .bodyToMono(WeatherResponseDto.class)
                .block();
    }

}
