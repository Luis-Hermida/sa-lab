package com.luis.movie.controller;

import com.luis.movie.domain.Genre;
import com.luis.movie.dto.MovieDto;
import com.luis.movie.entity.Movie;
import com.luis.movie.service.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

  private MovieService service;

  public MovieController(MovieService movieService) {
    this.service = movieService;
  }

  @GetMapping
  public List<MovieDto> getAll() {
    return this.service.getAll();
  }

  @GetMapping("{genre}")
  public List<MovieDto> getAll(@PathVariable Genre genre) {
    return this.service.getAll(genre);
  }
}
