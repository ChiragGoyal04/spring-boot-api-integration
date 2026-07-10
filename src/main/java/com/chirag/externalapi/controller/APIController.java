package com.chirag.externalapi.controller;

import com.chirag.externalapi.dto.weather.WeatherDto;
import com.chirag.externalapi.service.APIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("weather")
public class APIController {

    @Autowired
    private APIService apiService;

    @GetMapping("/{location}")
    public ResponseEntity<WeatherDto> getWeather(@PathVariable String location) {
        return ResponseEntity.ok().body(apiService.fetchLongLat(location));
    }
}
