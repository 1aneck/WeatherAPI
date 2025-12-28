package org.M4lki.WeatherApiApp.controller;

import io.swagger.v3.oas.annotations.Parameter;
import org.M4lki.WeatherApiApp.City;
import org.M4lki.WeatherApiApp.dto.CurrentWeatherDto;
import org.M4lki.WeatherApiApp.service.CurrentWeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class WeatherController {
    CurrentWeatherService service;
    @Autowired
    public WeatherController(CurrentWeatherService weatherService) {
        service = weatherService;
    }

    @CrossOrigin
    @GetMapping("/weather")
    public List<CurrentWeatherDto> getWeath() {
        List<CurrentWeatherDto> weatherList = new ArrayList<>();
        for (City cityEnum : City.values()){
            weatherList.add(service.getWeatherForCity(cityEnum));

        }
        return weatherList;
    }

    @CrossOrigin
    @GetMapping("/weather/{city}")
    public CurrentWeatherDto getWeathForTheCity(@PathVariable("city")
                                                    @Parameter(name = "city", description = "Funguje pro: KAUTOKEINO, SAN_DIEGO, BANGKOK, DAKAR")
                                                    String city){
        City cityEnum = null;
        try {
            cityEnum = City.valueOf(city.toUpperCase());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return service.getWeatherForCity(cityEnum);
    }
}
