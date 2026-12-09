package com.luis.movie.service;

import com.luis.movie.domain.Genre;
import com.luis.movie.dto.MovieDto;
import com.luis.movie.mapper.EntityDtoMapper;
import com.luis.movie.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

  private final MovieRepository repository;

  public MovieService(MovieRepository repository) {
    this.repository = repository;
  }

  public List<MovieDto> getAll() {
    return this.repository.findAll().stream().map(EntityDtoMapper::toDto).toList();
  }

  public List<MovieDto> getAll(Genre genre) {
    return this.repository.fetchByGenre(genre).stream().map(EntityDtoMapper::toDto).toList();
  }
}
