package org.example.weatherapi.dto;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WeatherResponseDto {
    private String name;
    private Main main;
    private List<Weather> weather;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Main{
        private double temp;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Weather{
        private String description;
    }

}