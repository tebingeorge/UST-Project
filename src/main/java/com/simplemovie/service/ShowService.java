package com.simplemovie.service;

import com.simplemovie.entity.Movie;
import com.simplemovie.entity.Show_details;
import com.simplemovie.repository.MovieRepository;
import com.simplemovie.repository.ShowRepository;
import org.springframework.stereotype.Service;
import com.simplemovie.exception.MovieNotFoundException;
import com.simplemovie.exception.ShowNotFoundException;


import java.util.List;

@Service
public class ShowService {

    private final ShowRepository repo;
    private final MovieRepository movieRepo;

    public ShowService(ShowRepository repo, MovieRepository movieRepo) {
        this.repo = repo;
        this.movieRepo = movieRepo;
    }

    public Show_details createShow(Show_details show) {

        // 1️⃣ Fetch FULL Movie from DB
        Long movieId = show.getMovie().getMovieId();
        Movie movie = movieRepo.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with id " + movieId));

        // 2️⃣ 🔥 CRITICAL FIX: attach managed Movie to Show
        show.setMovie(movie);

        // 3️⃣ Save Show
        return repo.save(show);
    }

    public List<Show_details> getAllShows() {
        return repo.findAll();
    }


    public List<Show_details> getShowsByMovie(Long movieId) {

        // 1️⃣ Validate movie exists
        movieRepo.findById(movieId)
                .orElseThrow(() ->
                        new MovieNotFoundException("Movie not found with id: " + movieId)
                );

        // 2️⃣ Fetch shows
        List<Show_details> shows = repo.findByMovieMovieId(movieId);

        // 3️⃣ Handle no shows
        if (shows.isEmpty()) {
            throw new ShowNotFoundException(
                    "No shows available for movie id: " + movieId
            );
        }

        return shows;
    }
}