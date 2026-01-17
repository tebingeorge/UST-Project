package com.simplemovie.service;

import com.simplemovie.entity.Show_details;
import com.simplemovie.repository.ShowRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShowService {

    private final ShowRepository repo;

    public ShowService(ShowRepository repo) {
        this.repo = repo;
    }

    public Show_details createShow(Show_details show) {
        return repo.save(show);
    }

    public List<Show_details> getAllShows() {
        return repo.findAll();
    }

    public List<Show_details> getShowsByMovie(Long movieId) {
        return repo.findByMovieMovieId(movieId);
    }
}
