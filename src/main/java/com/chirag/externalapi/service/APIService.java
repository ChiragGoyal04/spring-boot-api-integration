package com.chirag.externalapi.service;

import com.chirag.externalapi.dto.weather.LongLatDto;
import com.chirag.externalapi.dto.weather.WeatherDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class APIService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${weather_api_key}")
    public String key;

    private static final String geoUrl="https://api.openweathermap.org/geo/1.0/direct?q={name}&limit=1&appid={API key}";

    private static final String weathUrl="https://api.openweathermap.org/data/2.5/weather?lat={latitude}&lon={longitude}&appid={API key}&units=metric";

    public WeatherDto fetchLongLat(String location){

        String longlaturl=geoUrl.replace("{name}", location).replace("{API key}", key);

        ResponseEntity<LongLatDto[]> response = restTemplate.exchange(longlaturl, HttpMethod.GET, null, LongLatDto[].class);
        if(response.getStatusCode().is2xxSuccessful()  && response.getBody() != null && response.getBody().length > 0){
            System.out.println(response.getBody()[0]);
            return fetchWeather(response.getBody()[0].lat, response.getBody()[0].lon);
        }
        throw new IllegalArgumentException("Invalid location");
    }

    public WeatherDto fetchWeather(Double lat, Double lon){
        String weatherUrl=weathUrl.replace("{latitude}", lat.toString()).replace("{longitude}", lon.toString()).replace("{API key}", key);

        ResponseEntity<WeatherDto> weatherDtoResponseEntity = restTemplate.exchange(weatherUrl, HttpMethod.GET, null, WeatherDto.class);

        if (weatherDtoResponseEntity.getStatusCode().is2xxSuccessful()) {
            System.out.println(weatherDtoResponseEntity.getBody());
            return weatherDtoResponseEntity.getBody();
        }
        return null;
    }

}
