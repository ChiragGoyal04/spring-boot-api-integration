package com.chirag.externalapi.dto.weather;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
@Getter
@Setter
public class LongLatDto {
    public String name;
    public double lat;
    public double lon;
    public String country;
    public String state;
}
