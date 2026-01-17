package com.simplemovie.repository;

import com.simplemovie.entity.Show_details;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show_details, Long> {
    List<Show_details> findByMovieMovieId(Long movieId);
}
