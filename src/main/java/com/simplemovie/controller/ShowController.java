package com.simplemovie.controller;

import com.simplemovie.entity.Show_details;
import com.simplemovie.service.ShowService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/")
public class ShowController {

    private final ShowService service;

    public ShowController(ShowService service) {
        this.service = service;
    }

    @PostMapping("/createShow")
    public Show_details createShow(@RequestBody Show_details show) {
        return service.createShow(show);
    }

    @GetMapping("/show_details")
    public List<Show_details> getAllShows() {
        return service.getAllShows();
    }

    @GetMapping("/show_details/{movieId}")
    public List<Show_details> getShowsByMovie(@PathVariable Long movieId) {
        return service.getShowsByMovie(movieId);
    }
}
