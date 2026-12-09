package com.luis.movie.dto;

import com.luis.movie.domain.Genre;

public record MovieDto(Integer id, String title, Integer releaseYear, Genre genre) {
}
