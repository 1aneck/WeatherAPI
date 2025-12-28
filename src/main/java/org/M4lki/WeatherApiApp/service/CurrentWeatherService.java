package org.M4lki.WeatherApiApp.service;

import org.M4lki.WeatherApiApp.City;
import org.M4lki.WeatherApiApp.connector.WeatherApiCurrentConnector;
import org.M4lki.WeatherApiApp.dto.CurrentWeatherDto;
import org.M4lki.WeatherApiApp.dto.WeatherApiCurrentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CurrentWeatherService {
    WeatherApiCurrentConnector connector;

    @Autowired
    public CurrentWeatherService(WeatherApiCurrentConnector connector) {
        this.connector = connector;
    }

    public CurrentWeatherDto getWeatherForCity(City cityEnum){
        //WeatherApiCurrentConnector connector = new WeatherApiCurrentConnector();
        WeatherApiCurrentDto dataFromApi = connector.getWeatherForCity(cityEnum.name());
        return transformDto(dataFromApi);
    }
    public CurrentWeatherDto transformDto (WeatherApiCurrentDto dataFromApi){
        CurrentWeatherDto result = new CurrentWeatherDto();
        result.setLocation(dataFromApi.getLocation().getName());
        result.setRel_humidity(dataFromApi.getCurrent().getHumidity());
        result.setTimestamp(dataFromApi.getCurrent().getLast_updated());
        result.setWindSpeed_mps(dataFromApi.getCurrent().getWind_mph());
        result.setWeatherDescription(dataFromApi.getCurrent().getCondition().getText());
        result.setTemp_celsius(dataFromApi.getCurrent().getTemp_c());
        result.setWindDirection(dataFromApi.getCurrent().getWind_dir());
        return result;
    }
}
