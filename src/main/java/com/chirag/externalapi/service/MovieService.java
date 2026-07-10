package com.chirag.externalapi.service;

import com.chirag.externalapi.dto.movie.MovieResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MovieService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${movie_api_key}")
    private String api_key;

    private static final String BASE_URL ="https://www.omdbapi.com/?t=name&apikey=placeholder";

    public MovieResponseDto findMovie(String name){
        String url = BASE_URL.replace("name",name).replace("placeholder",api_key);

        System.out.println("url:"+url);

        ResponseEntity<MovieResponseDto> responseDto=restTemplate.exchange(url, HttpMethod.GET,null,MovieResponseDto.class);
        System.out.println(responseDto.getBody());
        return responseDto.getBody();
    }
}
