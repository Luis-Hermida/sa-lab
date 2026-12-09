package com.luis.movie.mapper;

import com.luis.movie.dto.MovieDto;
import com.luis.movie.entity.Movie;

public class EntityDtoMapper {

  public static MovieDto toDto(Movie movie) {
    return new MovieDto(
      movie.getId(),
      movie.getName(),
      movie.getReleaseYear(),
      movie.getGenre()
    );
  }
}
