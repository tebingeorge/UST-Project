package com.simplemovie.controller;

import com.simplemovie.entity.Movie;
import com.simplemovie.service.MovieService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(path="/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @PostMapping("/createMovie")
    public Movie addMovie(@RequestBody(required = false) Movie movie) {
    	System.out.println("Movie = " + movie);
        return service.addMovie(movie);
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return service.getAllMovies();
    }
    
    @GetMapping("/api/movies/{id}")
    public String testGet() {
         System.out.println("Hello World");
         return "Hello World";
    }

}
