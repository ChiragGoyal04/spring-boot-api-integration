package com.chirag.externalapi.dto.weather;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class WeatherDto {

    private List<WeatherInfo> weather;

    private MainInfo main;

    private Integer visibility;

    private SysInfo sys;

    @Data
    @Getter
    @Setter
    public static class MainInfo {

        private Double temp;

        @JsonProperty("feels_like")
        private Double feelsLike;

        @JsonProperty("temp_min")
        private Double tempMin;

        @JsonProperty("temp_max")
        private Double tempMax;

        private Integer pressure;

        private Integer humidity;
    }

    @Data
    @Getter
    @Setter
    public static class SysInfo {

        private String country;
    }

    @Data
    @Getter
    @Setter
    public static class WeatherInfo {

        private String main;

        private String description;
    }
}