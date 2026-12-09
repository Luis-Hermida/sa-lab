package com.luis.movie.repository;

import com.luis.movie.domain.Genre;
import com.luis.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {
  List<Movie> fetchByGenre(Genre genre);
}
