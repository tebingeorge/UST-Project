package com.simplemovie.service;

import com.simplemovie.entity.Movie;
import com.simplemovie.entity.Show_details;
import com.simplemovie.repository.MovieRepository;
import com.simplemovie.repository.ShowRepository;
import org.springframework.stereotype.Service;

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
        return repo.findByMovieMovieId(movieId);
    }
}
