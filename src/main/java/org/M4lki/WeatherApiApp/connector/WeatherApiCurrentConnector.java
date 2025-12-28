package org.M4lki.WeatherApiApp.connector;

import org.M4lki.WeatherApiApp.dto.WeatherApiCurrentDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;

@Component
public class WeatherApiCurrentConnector {
    private static String baseUrl = "https://api.weatherapi.com/v1/";
    private static String endpoint = "current.";
    private static String format = "json";
    private static String key = "f668d66ebdac4409a0281314250812";
    public WeatherApiCurrentDto getWeatherForCity(String city){
        String url = baseUrl + endpoint + format + "?key=" + key + "&q=" + city;
        RestTemplate template = new RestTemplate();

        URI uri = null;
        try {
            uri = new URI(url);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        ResponseEntity<WeatherApiCurrentDto> response = template.getForEntity(uri, WeatherApiCurrentDto.class);

        return response.getBody();
    }
}
