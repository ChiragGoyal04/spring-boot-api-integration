package com.chirag.externalapi.controller;

import com.chirag.externalapi.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("movie/")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("{name}")
    public ResponseEntity<?> getMovie(@PathVariable String name) {
        return ResponseEntity.ok().body(movieService.findMovie(name));
    }
}
